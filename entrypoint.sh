#!/bin/bash
# entrypoint.sh - Script de entrada para contenedor de pruebas

set -e

echo "=========================================="
echo "🚀 Iniciando pruebas automatizadas HerAlf"
echo "=========================================="

# Variables de entorno con valores por defecto
ENVIRONMENT=${ENVIRONMENT:-ci}
BROWSER=${BROWSER:-chrome}
HEADLESS=${HEADLESS:-true}
TAGS=${TAGS:-"@regresion"}
THREADS=${THREADS:-2}

echo "Configuración:"
echo "- Ambiente: $ENVIRONMENT"
echo "- Navegador: $BROWSER"
echo "- Headless: $HEADLESS"
echo "- Tags: $TAGS"
echo "- Threads: $THREADS"
echo "=========================================="

# Iniciar Xvfb para navegadores headless (si es necesario)
if [ "$HEADLESS" = "true" ]; then
    echo "Iniciando Xvfb para modo headless..."
    Xvfb :99 -screen 0 1920x1080x24 &
    export DISPLAY=:99
    sleep 2
fi

# Función para limpiar al salir
cleanup() {
    echo "=========================================="
    echo "🧹 Limpiando recursos..."
    if [ "$HEADLESS" = "true" ]; then
        pkill -f Xvfb
    fi
    echo "✅ Limpieza completada"
    echo "=========================================="
}

# Configurar trap para limpieza
trap cleanup EXIT

# Ejecutar pruebas
echo "📊 Ejecutando pruebas..."
echo "=========================================="

# Comando Maven base
MAVEN_CMD="mvn test -Dtest=CustomRunner"

# Agregar parámetros según variables de entorno
if [ -n "$TAGS" ]; then
    MAVEN_CMD="$MAVEN_CMD -Dcucumber.filter.tags=\"$TAGS\""
fi

if [ -n "$BROWSER" ]; then
    MAVEN_CMD="$MAVEN_CMD -Dbrowser=$BROWSER"
fi

if [ -n "$HEADLESS" ]; then
    MAVEN_CMD="$MAVEN_CMD -Dheadless=$HEADLESS"
fi

if [ -n "$THREADS" ] && [ "$THREADS" -gt 1 ]; then
    MAVEN_CMD="$MAVEN_CMD -Dcucumber.execution.parallel.enabled=true"
    MAVEN_CMD="$MAVEN_CMD -Dcucumber.execution.parallel.config.strategy=fixed"
    MAVEN_CMD="$MAVEN_CMD -Dcucumber.execution.parallel.config.fixed.parallelism=$THREADS"
fi

# Ejecutar comando
echo "Comando: $MAVEN_CMD"
echo "=========================================="
eval $MAVEN_CMD

# Verificar resultado
TEST_RESULT=$?
echo "=========================================="
if [ $TEST_RESULT -eq 0 ]; then
    echo "✅ Todas las pruebas pasaron exitosamente"
    echo "📈 Reportes disponibles en: target/cucumber-reports/"
else
    echo "❌ Algunas pruebas fallaron (código: $TEST_RESULT)"
    echo "📋 Revisar reportes en: target/cucumber-reports/"
fi
echo "=========================================="

exit $TEST_RESULT