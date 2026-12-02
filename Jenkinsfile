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
                echo 'Compiling Java Application'
                bat 'javac app.java AppTest.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing automated tests'
                bat 'java -cp . AppTest'
            }
        }

        stage('Run Application') {
            steps {
                echo 'Running Java Application'
                bat 'java -cp . app'
            }
        }
    }

    post {
        success {
            echo 'CI Pipeline completed successfully'
        }
        failure {
            echo 'Pipeline failed'
        }
    }
}
