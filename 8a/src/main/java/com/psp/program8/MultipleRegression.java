package com.psp.program8;

import java.util.List;

/** PSP2.1 Program 8: multiple regression on added, reused, and modified LOC. */
public final class MultipleRegression {
    private static final int COEFFICIENT_COUNT = 4;

    public Result analyze(List<Observation> observations, double added, double reused, double modified) {
        if (observations == null) throw new IllegalArgumentException("Se requieren datos históricos.");
        int n = observations.size();
        if (n <= COEFFICIENT_COUNT) throw new IllegalArgumentException("Se requieren más de cuatro observaciones (dof = n - 4).");
        requireFinite(added, "LOC agregadas"); requireFinite(reused, "LOC reutilizadas"); requireFinite(modified, "LOC modificadas");

        double[][] normal = new double[COEFFICIENT_COUNT][COEFFICIENT_COUNT + 1];
        double[] means = new double[4];
        for (Observation o : observations) {
            if (o == null) throw new IllegalArgumentException("Una observación no puede ser nula.");
            double[] row = {1.0, o.added(), o.reused(), o.modified()};
            requireFinite(o.hours(), "horas");
            for (int i=0;i<4;i++) {
                for (int j=0;j<4;j++) normal[i][j] += row[i]*row[j];
                normal[i][4] += row[i]*o.hours();
            }
        }
        means[0] = 0.0;
        for (Observation o : observations) { means[1]+=o.added(); means[2]+=o.reused(); means[3]+=o.modified(); }
        for(int j=1;j<4;j++) means[j]/=n;
        double[] beta = solve(normal);
        double predicted = beta[0]+beta[1]*added+beta[2]*reused+beta[3]*modified;
        double sse=0;
        for(Observation o: observations) {
            double residual=o.hours()-(beta[0]+beta[1]*o.added()+beta[2]*o.reused()+beta[3]*o.modified());
            sse+=residual*residual;
        }
        int dof=n-4;
        double sigma=Math.sqrt(sse/dof);
        double[] ss={0,0,0};
        for(Observation o:observations){ss[0]+=sq(o.added()-means[1]);ss[1]+=sq(o.reused()-means[2]);ss[2]+=sq(o.modified()-means[3]);}
        for(double v:ss) if(v==0) throw new IllegalArgumentException("Cada categoría LOC debe variar en los datos históricos.");
        double factor=1.0+1.0/n+sq(added-means[1])/ss[0]+sq(reused-means[2])/ss[1]+sq(modified-means[3])/ss[2];
        double t=studentTQuantileFromCenterArea(0.35,dof);
        double range=t*sigma*Math.sqrt(factor);
        return new Result(n,dof,beta[0],beta[1],beta[2],beta[3],predicted,sigma,t,range,predicted+range,predicted-range);
    }

    /** Partial pivoting Gaussian elimination followed by back substitution. */
    static double[] solve(double[][] source) {
        int n=source.length; double[][] a=new double[n][n+1];
        for(int i=0;i<n;i++) a[i]=source[i].clone();
        for(int col=0;col<n;col++) {
            int pivot=col;
            for(int row=col+1;row<n;row++) if(Math.abs(a[row][col])>Math.abs(a[pivot][col])) pivot=row;
            if(Math.abs(a[pivot][col])<1e-12) throw new IllegalArgumentException("No existe una solución única: matriz singular.");
            double[] tmp=a[col];a[col]=a[pivot];a[pivot]=tmp;
            for(int row=col+1;row<n;row++) {
                double multiplier=a[row][col]/a[col][col];
                for(int j=col;j<=n;j++) a[row][j]-=multiplier*a[col][j];
            }
        }
        double[] x=new double[n];
        for(int i=n-1;i>=0;i--){double rhs=a[i][n];for(int j=i+1;j<n;j++)rhs-=a[i][j]*x[j];x[i]=rhs/a[i][i];}
        return x;
    }

    private static double studentTQuantileFromCenterArea(double area,int dof) {
        double lo=0,hi=1;
        while(integrateT(hi,dof)<area) hi*=2;
        for(int i=0;i<55;i++){double mid=(lo+hi)/2;if(integrateT(mid,dof)<area)lo=mid;else hi=mid;}
        return (lo+hi)/2;
    }
    private static double integrateT(double upper,int dof) {
        int intervals=Math.max(1000,(int)Math.ceil(upper*2000));if((intervals&1)==1)intervals++;
        double h=upper/intervals,sum=density(0,dof)+density(upper,dof);
        for(int i=1;i<intervals;i++)sum+=(i%2==0?2:4)*density(i*h,dof);
        return sum*h/3;
    }
    private static double density(double t,int dof) {
        double v=dof;return Math.exp(logGamma((v+1)/2)-logGamma(v/2)-0.5*Math.log(v*Math.PI)-((v+1)/2)*Math.log1p(t*t/v));
    }
    private static double logGamma(double z) {
        double[] c={676.5203681218851,-1259.1392167224028,771.32342877765313,-176.61502916214059,12.507343278686905,-0.13857109526572012,9.9843695780195716e-6,1.5056327351493116e-7};
        if(z<0.5)return Math.log(Math.PI)-Math.log(Math.sin(Math.PI*z))-logGamma(1-z);
        z--;double x=0.99999999999980993;for(int i=0;i<c.length;i++)x+=c[i]/(z+i+1);double t=z+c.length-0.5;
        return 0.5*Math.log(2*Math.PI)+(z+0.5)*Math.log(t)-t+Math.log(x);
    }
    private static void requireFinite(double x,String label){if(!Double.isFinite(x))throw new IllegalArgumentException(label+" debe ser un número finito.");}
    private static double sq(double x){return x*x;}

    public record Observation(double added,double reused,double modified,double hours) {
        public Observation { requireFinite(added,"LOC agregadas");requireFinite(reused,"LOC reutilizadas");requireFinite(modified,"LOC modificadas");requireFinite(hours,"horas"); }
    }
    public record Result(int n,int degreesOfFreedom,double beta0,double beta1,double beta2,double beta3,
                         double projectedHours,double residualSigma,double t035,double range70,
                         double upperPredictionInterval,double lowerPredictionInterval) { }
}
