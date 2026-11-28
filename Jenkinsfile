pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build') {
            steps {
                bat '.\\mvnw.cmd clean package -DskipTests'
            }
        }
        stage('Unit Tests') {
            steps {
                bat '.\\mvnw.cmd test'
            }
        }
    }
    post {
        always {
            echo 'Publishing JUnit test results...'
            junit allowEmptyResults: true,
                  testResults: '**/target/surefire-reports/*.xml'
            echo 'Cleaning Jenkins workspace...'
            cleanWs()
        }
        success {
            echo 'Pipeline completed successfully!'
        }
        failure {
            echo 'Pipeline failed! Check the Jenkins console logs.'
        }
    }
}