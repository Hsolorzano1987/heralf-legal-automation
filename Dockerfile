# Dockerfile para pruebas automatizadas de HerAlf Legal
# ======================================================

# Usar imagen base con Maven y Java 21
FROM maven:3.9-eclipse-temurin-21-alpine AS builder

# Instalar dependencias del sistema para Chrome y Firefox
RUN apk add --no-cache \
    chromium \
    chromium-chromedriver \
    firefox-esr \
    ttf-freefont \
    font-noto-emoji \
    wget \
    xvfb \
    wait4ports \
    bash

# Configurar variables de entorno para navegadores
ENV CHROME_BIN=/usr/bin/chromium-browser \
    CHROMEDRIVER_PATH=/usr/bin/chromedriver \
    FIREFOX_BIN=/usr/bin/firefox \
    DISPLAY=:99

# Crear directorio de trabajo
WORKDIR /app

# Copiar archivos del proyecto
COPY pom.xml .
COPY src ./src

# Descargar dependencias
RUN mvn dependency:go-offline

# Copiar todo el proyecto
COPY . .

# Etapa de ejecución
FROM builder AS runner

# Exponer puerto para reportes (opcional)
EXPOSE 9000

# Configurar script de entrada
COPY entrypoint.sh /entrypoint.sh
RUN chmod +x /entrypoint.sh

# Salud check para el contenedor
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
  CMD ps aux | grep java | grep -v grep || exit 1

# Punto de entrada
ENTRYPOINT ["/entrypoint.sh"]