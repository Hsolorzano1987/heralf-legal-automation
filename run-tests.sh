#!/bin/bash
# run-tests.sh - Script para ejecutar pruebas localmente

echo "🧪 Ejecutor de pruebas HerAlf Legal"
echo "====================================="

# Opciones por defecto
TAGS="@regresion"
BROWSER="chrome"
HEADLESS="false"
PROFILE="local"

# Mostrar ayuda
show_help() {
    echo "Uso: $0 [opciones]"
    echo ""
    echo "Opciones:"
    echo "  -t, --tags TAG      Tags de Cucumber (default: @regresion)"
    echo "  -b, --browser NAV   Navegador: chrome, firefox (default: chrome)"
    echo "  -h, --headless      Ejecutar en modo headless"
    echo "  -p, --profile PERF  Perfil Maven: local, ci, parallel (default: local)"
    echo "  -a, --all           Ejecutar todas las pruebas"
    echo "  -s, --smoke         Ejecutar solo smoke tests"
    echo "  -f, --form          Ejecutar solo pruebas de formulario"
    echo "  -n, --nav           Ejecutar solo pruebas de navegación"
    echo "  --help              Mostrar esta ayuda"
    echo ""
    echo "Ejemplos:"
    echo "  $0                     # Pruebas de regresión en Chrome con UI"
    echo "  $0 -t @formulario      # Solo pruebas de formulario"
    echo "  $0 -b firefox -h       # Firefox en modo headless"
    echo "  $0 -p parallel         # Ejecución paralela con 4 threads"
}

# Parsear argumentos
while [[ $# -gt 0 ]]; do
    case $1 in
        -t|--tags)
            TAGS="$2"
            shift 2
            ;;
        -b|--browser)
            BROWSER="$2"
            shift 2
            ;;
        -h|--headless)
            HEADLESS="true"
            shift
            ;;
        -p|--profile)
            PROFILE="$2"
            shift 2
            ;;
        -a|--all)
            TAGS=""
            shift
            ;;
        -s|--smoke)
            TAGS="@smoke"
            shift
            ;;
        -f|--form)
            TAGS="@formulario"
            shift
            ;;
        -n|--nav)
            TAGS="@navegacion"
            shift
            ;;
        --help)
            show_help
            exit 0
            ;;
        *)
            echo "Opción desconocida: $1"
            show_help
            exit 1
            ;;
    esac
done

echo "Configuración:"
echo "- Tags: ${TAGS:-'todos'}"
echo "- Navegador: $BROWSER"
echo "- Headless: $HEADLESS"
echo "- Perfil: $PROFILE"
echo "====================================="

# Construir comando Maven
CMD="mvn test -P$PROFILE -Dbrowser=$BROWSER -Dheadless=$HEADLESS"

if [ -n "$TAGS" ]; then
    CMD="$CMD -Dcucumber.filter.tags=\"$TAGS\""
fi

echo "Ejecutando: $CMD"
echo "====================================="
eval $CMD

# Resultado
if [ $? -eq 0 ]; then
    echo "✅ Pruebas completadas exitosamente!"
    echo "📊 Reportes: file://$(pwd)/target/cucumber-reports/all-tests.html"
else
    echo "❌ Algunas pruebas fallaron"
    echo "📋 Ver reportes para detalles"
fi