package com.psp.program7;

/** PROBE calculations required by PSP2.1 Program 7. */
public class ProbeCalculator {
    public Analysis analyze(double[] x, double[] y, double estimate) {
        if (x == null || y == null) throw new IllegalArgumentException("x e y son obligatorios.");
        if (x.length != y.length) throw new IllegalArgumentException("x e y deben tener igual longitud.");
        int n=x.length;
        if (n < 3) throw new IllegalArgumentException("Se requieren al menos tres pares de datos.");
        if (!Double.isFinite(estimate)) throw new IllegalArgumentException("La estimación debe ser finita.");
        double xbar=0, ybar=0;
        for (int i=0;i<n;i++) {
            if (!Double.isFinite(x[i]) || !Double.isFinite(y[i])) throw new IllegalArgumentException("Todos los datos deben ser finitos.");
            xbar+=x[i]; ybar+=y[i];
        }
        xbar/=n; ybar/=n;
        double sxx=0, syy=0, sxy=0;
        for (int i=0;i<n;i++) { double dx=x[i]-xbar, dy=y[i]-ybar; sxx+=dx*dx; syy+=dy*dy; sxy+=dx*dy; }
        if (sxx==0 || syy==0) throw new IllegalArgumentException("x e y deben variar para calcular correlación.");
        double r=Math.max(-1,Math.min(1,sxy/Math.sqrt(sxx*syy))), r2=r*r;
        double tStat, tail;
        if (r2>=1) { tStat=Math.copySign(Double.POSITIVE_INFINITY,r); tail=0; }
        else { tStat=r*Math.sqrt((n-2)/(1-r2)); tail=1-2*integrateStudentT(0,Math.abs(tStat),n-2); }
        double beta1=sxy/sxx, beta0=ybar-beta1*xbar, prediction=beta0+beta1*estimate;
        double sse=0;
        for(int i=0;i<n;i++){ double e=y[i]-(beta0+beta1*x[i]); sse+=e*e; }
        double sigma=Math.sqrt(sse/(n-2));
        double t70=studentTQuantileFromCenterArea(0.35,n-2);
        double range=t70*sigma*Math.sqrt(1+1.0/n+(estimate-xbar)*(estimate-xbar)/sxx);
        return new Analysis(n,r,r2,tStat,tail,beta0,beta1,estimate,prediction,sigma,range,prediction+range,prediction-range);
    }

    private static double integrateStudentT(double a,double b,int dof) {
        if(b<=a) return 0;
        int intervals=Math.max(1000,(int)Math.ceil((b-a)*2000));
        if((intervals&1)!=0) intervals++;
        double h=(b-a)/intervals, sum=studentTDensity(a,dof)+studentTDensity(b,dof);
        for(int i=1;i<intervals;i++) sum+=(i%2==0?2:4)*studentTDensity(a+i*h,dof);
        return sum*h/3;
    }

    private static double studentTDensity(double t,int dof) {
        double v=dof;
        return Math.exp(logGamma((v+1)/2)-logGamma(v/2)-0.5*Math.log(v*Math.PI)-((v+1)/2)*Math.log1p(t*t/v));
    }

    private static double logGamma(double z) {
        double[] c={676.5203681218851,-1259.1392167224028,771.32342877765313,-176.61502916214059,12.507343278686905,-0.13857109526572012,9.9843695780195716e-6,1.5056327351493116e-7};
        if(z<0.5) return Math.log(Math.PI)-Math.log(Math.sin(Math.PI*z))-logGamma(1-z);
        z-=1; double x=0.99999999999980993;
        for(int i=0;i<c.length;i++) x+=c[i]/(z+i+1);
        double t=z+c.length-0.5;
        return 0.5*Math.log(2*Math.PI)+(z+0.5)*Math.log(t)-t+Math.log(x);
    }

    private static double studentTQuantileFromCenterArea(double area,int dof) {
        double lo=0,hi=1;
        while(integrateStudentT(0,hi,dof)<area) hi*=2;
        for(int i=0;i<60;i++){double mid=(lo+hi)/2;if(integrateStudentT(0,mid,dof)<area)lo=mid;else hi=mid;}
        return (lo+hi)/2;
    }

    public record Analysis(int n,double correlation,double coefficientOfDetermination,double tStatistic,
            double significanceTailArea,double intercept,double slope,double estimate,
            double prediction,double residualStandardDeviation,double predictionRange,
            double upperPredictionInterval,double lowerPredictionInterval) { }
}
