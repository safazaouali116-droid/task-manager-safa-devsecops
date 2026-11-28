
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Source code is managed by Jenkins SCM'
            }
        }

        stage('Build and Test') {
            steps {
                sh 'mvn clean verify'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t safaza/task-manager-safa:1.0.0 .'
            }
        }
    }

    post {
        success {
            echo 'Pipeline executed successfully!'
        }
        failure {
            echo 'Pipeline failed. Check the logs.'
        }
    }
}

