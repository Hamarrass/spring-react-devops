pipeline {
  agent any
  environment {
    DOCKERHUB_CREDENTIALS = credentials('dockerhub-creds')
    REPO = "hassane"
  }

  stages {
    stage('Checkout') {
      steps { checkout scm }
    }
    stage('Build Backend') {
      steps { dir('backend') { sh 'mvn clean package -DskipTests' } }
    }
    stage('Build Frontend') {
      steps { dir('frontend') { sh 'npm install && npm run build' } }
    }
    stage('Docker Build & Push') {
      steps {
        script {
          docker.withRegistry('', 'dockerhub-creds') {
            docker.build("${REPO}/todo-backend:latest", "backend").push()
            docker.build("${REPO}/todo-frontend:latest", "frontend").push()
          }
        }
      }
    }
    stage('Deploy to Kubernetes') {
      steps {
        sh '''
          kubectl apply -f k8s/
        '''
      }
    }
  }
}
