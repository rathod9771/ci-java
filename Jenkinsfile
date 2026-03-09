pipeline {
    agent any 
    environment {
        DOCKERHUB_CREDENTIALS = credentials('dockerhub-creds') 
        IMAGE_NAME = "kuma906/fullstack-hello"
    }
    stages {
        stage('Build & Test') {
            agent {
                docker { 
                    image 'eclipse-temurin:17-jdk'
                    // Using a semicolon to separate image and args correctly
                    args '-u root' 
                }
            }
            steps {
                sh 'chmod +x mvnw'
                // Pointing repo to a local folder inside the workspace
                sh './mvnw clean package -DskipTests -Dmaven.repo.local=.m2/repository'
            }
        }
        stage('Build Docker Image') {
            steps {
                // Using the build number to keep image tags unique
                sh "docker build -t ${IMAGE_NAME}:${env.BUILD_NUMBER} ."
            }
        }
        stage('Push to DockerHub') {
            steps {
                script {
                    docker.withRegistry('', 'dockerhub-creds') {
                        sh "docker push ${IMAGE_NAME}:${env.BUILD_NUMBER}"
                    }
                }
            }
        }
    }
}