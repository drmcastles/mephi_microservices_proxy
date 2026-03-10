# 1. Используем образ только с JRE (он легче, чем JDK)
FROM eclipse-temurin:17-jre-alpine

# 2. Создаем рабочую директорию
WORKDIR /app

# 3. Копируем готовый jar из локальной папки target в образ
# Убедитесь, что имя файла совпадает с тем, что у вас локально
COPY target/client-service-1.0.0.jar app.jar

# 4. Указываем команду запуска
ENTRYPOINT ["java", "-jar", "app.jar"]