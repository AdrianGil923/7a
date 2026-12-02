node('agent') {
    try {
        stage('Build') {
            checkout scm
            sh 'mvn -B -ntp -DskipTests clean package'
        }

        stage('Test') {
            try {
                sh 'mvn -B -ntp verify'
            } finally {
                junit testResults: 'target/surefire-reports/TEST-*.xml', allowEmptyResults: true
            }
        }

        stage('Deliver') {
            sh './scripts/run-tests.sh'
        }
    } finally {
        archiveArtifacts artifacts: 'target/site/jacoco/**, target/*.jar', allowEmptyArchive: true, fingerprint: true
    }
}
