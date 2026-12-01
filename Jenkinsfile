pipeline{
    agent any
    tools{
        // En este Jenkins la instalacion de Maven se llama devops_maven (practica U4_5)
        maven 'devops_maven'
    }
    triggers{
        githubPush()
    }
    environment{
        // El pom.xml esta en la raiz del repositorio
        POM="pom.xml"
    }
    stages{
        stage('Descarga'){
            steps{
                git url:'https://github.com/pdrccx/CalculadoraBasica.git', branch:'main'
            }
        }
        stage('Compilacion'){
            steps{
                sh 'mvn -f $POM -B package'
            }
        }
        stage('Prueba'){
            steps{
                sh 'mvn -f $POM test'
            }
            post{
                always{
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        stage('Empaquetado'){
            steps{
                archiveArtifacts artifacts: 'target/*.jar', fingerprint:true
            }
        }
    }
}
