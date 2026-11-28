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
        success {
            echo 'Pipeline completed successfully!'
        }
        failure {
            echo 'Pipeline failed! Check the Jenkins console logs.'
        }
        always {
            echo 'Cleaning Jenkins workspace...'
            cleanWs()
        }
    }
}