# Estágio 1: Build da aplicação usando o Maven
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
# Copia apenas o pom.xml primeiro para aproveitar o cache do Docker
COPY pom.xml .
# Baixa as dependências do projeto
RUN mvn dependency:go-offline
# Copia o código fonte e compila o .jar
COPY src ./src
RUN mvn clean package -DskipTests

# Estágio 2: Imagem final enxuta apenas com o JRE para rodar a aplicação
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
# Copia o .jar gerado no estágio anterior
COPY --from=build /app/target/*.jar app.jar
# Expõe a porta que o Spring Boot vai rodar
EXPOSE 8080
# Comando de inicialização
ENTRYPOINT ["java", "-jar", "app.jar"]