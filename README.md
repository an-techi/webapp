Testing build periodically.
# Jenkins Private Repository Demo

A small Maven web application for practicing Jenkins with a private GitHub repository.

## Requirements
- JDK 8 or later (the project targets Java 8 bytecode)
- Maven 3.6 or later

## Build and test locally
```bash
mvn clean test
mvn clean package
```

The WAR file is created at:
```text
target/jenkins-private-demo.war
```

## Jenkins Freestyle job
1. Configure the Git repository URL for your private GitHub repository.
2. Select the Jenkins credential containing your GitHub username and a read-only Personal Access Token.
3. Add an Execute shell build step:
```bash
mvn -B clean test package
```
4. Optionally archive this artifact:
```text
target/*.war
```

Do not commit your GitHub token or other credentials to this repository.
