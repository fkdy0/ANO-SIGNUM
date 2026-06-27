# Минимальный Dockerfile для запуска консольного Java-проекта
FROM eclipse-temurin:17-jdk

WORKDIR /app

# Копируем исходники проекта
COPY src ./src

# Компилируем Java-код
RUN javac src/*.java

# Запуск приложения
CMD ["java", "-cp", "src", "Main"]
