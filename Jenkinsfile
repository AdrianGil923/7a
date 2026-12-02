node('agent') {
    try {
        stage('Build') {
            checkout scm
            sh 'mvn -B -ntp -DskipTests clean package'
        }

        stage('Prueba 1') {
            sh 'mvn -B -ntp -Dtest=Prueba1TamanoTest test'
        }
        stage('Prueba 2') {
            sh 'mvn -B -ntp -Dtest=Prueba2HorasTest test'
        }
        stage('Prueba 3') {
            sh 'mvn -B -ntp -Dtest=Prueba3TamanoTest test'
        }
        stage('Prueba 4') {
            sh 'mvn -B -ntp -Dtest=Prueba4HorasTest test'
        }
        stage('Reportes') {
            sh 'mvn -B -ntp -DskipTests jacoco:report'
        }

        stage('Deliver') {
            sh './scripts/run-tests.sh'
        }
    } finally {
        junit testResults: 'target/surefire-reports/TEST-*.xml', allowEmptyResults: true
        archiveArtifacts artifacts: 'target/site/jacoco/**, target/*.jar', allowEmptyArchive: true, fingerprint: true
    }
}
