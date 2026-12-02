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
            sh 'mvn -B -ntp compile exec:java -Dexec.args="src/test/resources/com/psp/program7/prueba-1-tamano.txt"'
            sh 'mvn -B -ntp compile exec:java -Dexec.args="src/test/resources/com/psp/program7/prueba-2-horas.txt"'
            sh 'mvn -B -ntp compile exec:java -Dexec.args="src/test/resources/com/psp/program7/prueba-3-tamano-demo.txt"'
            sh 'mvn -B -ntp compile exec:java -Dexec.args="src/test/resources/com/psp/program7/prueba-4-horas-demo.txt"'
        }
    } finally {
        archiveArtifacts artifacts: 'target/site/jacoco/**, target/*.jar', allowEmptyArchive: true, fingerprint: true
    }
}
