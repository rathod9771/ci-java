pipeline {
    agent any // We will run docker commands directly
    environment {
        DOCKERHUB_CREDENTIALS = credentials('dockerhub-creds') // Set this up in Jenkins credentials
        IMAGE_NAME = "kuma906/fullstack-hello"
    }
    stages {
        stage('Build & Test') {
            agent {
                docker { image 'eclipse-temurin:17-jdk' args '-u root' }
            }
            steps {

                 // ADD THIS LINE FIRST: Grants execute permission to the wrapper
                sh 'chmod +x mvnw'

                sh './mvnw clean package -DskipTests -Dmaven.repo.local=.m2/repository'
            }
        }
        stage('Build Docker Image') {
            steps {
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
       /* stage('Update K8s Manifest') {
            steps {
                // Automatically updates the K8s deployment file with the new image tag
                sh "sed -i 's|image: ${IMAGE_NAME}:.*|image: ${IMAGE_NAME}:${env.BUILD_NUMBER}|g' k8s/deployment.yaml"
                // Here you would add git commit/push steps to commit the new YAML back to your repo
            }
        }    */
    }
}