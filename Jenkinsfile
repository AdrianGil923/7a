node('agent') {
    try {
        stage('Build') {
            checkout scm
            sh 'mvn -B -ntp -DskipTests clean package'
        }

        stage('Test') {
            sh 'mvn -B -ntp verify'
        }

        stage('Deliver') {
            sh './scripts/run-tests.sh'
        }
    } finally {
        junit testResults: 'target/surefire-reports/TEST-*.xml', allowEmptyResults: true
        archiveArtifacts artifacts: 'target/site/jacoco/**, target/*.jar', allowEmptyArchive: true, fingerprint: true
    }
}
