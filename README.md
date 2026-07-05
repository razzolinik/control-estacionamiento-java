# 🅿️ Sistema de Estacionamiento

Un sistema de gestión de estacionamiento desarrollado en **Java** que permite administrar la entrada, salida y registro de vehículos en un estacionamiento.

## 📋 Descripción

Este proyecto es una aplicación de escritorio que gestiona:
- **Ingreso de vehículos** con patente y número de lugar asignado
- **Salida de vehículos** registrando la fecha y hora de salida
- **Historial completo** de todos los vehículos
- **Registro de vehículos pagados** que han salido del estacionamiento
- **Eliminación de vehículos** por patente

## ✨ Características

- ✅ Sistema interactivo por menú en consola
- ✅ Registro de fecha y hora de entrada/salida con `LocalDateTime`
- ✅ Validación de datos con excepciones personalizadas
- ✅ Almacenamiento de vehículos en memoria (ArrayLists)
- ✅ Ordenamiento de vehículos por número de lugar
- ✅ Validación de patentes con expresiones regulares

## 🏗️ Estructura del Proyecto

```
src/
├── RazzoliniKhiara/
│   ├── Estacionamiento.java         # Clase principal
│   ├── EstacionamientoApp.java      # Lógica de la aplicación
│   ├── Vehiculo.java                # Modelo de datos
│   └── ValidationException.java     # Excepción personalizada
└── utilidades/
    └── EntradaSalida.java           # Utilidades de entrada/salida
```

## 🚀 Funcionalidades del Menú

| Opción | Descripción |
|--------|-------------|
| **1** | Ingresar un nuevo vehículo al estacionamiento |
| **2** | Registrar la salida de un vehículo |
| **3** | Ver listado de vehículos que salieron y pagaron |
| **4** | Ver historial completo de almacenamiento |
| **5** | Eliminar un vehículo por patente |
| **0** | Salir del programa |

## 🔧 Requisitos

- **Java 8 o superior** (compatible con LocalDateTime)
- **NetBeans IDE** (proyecto configurado como NetBeans)

## 💻 Compilación y Ejecución

### Usando NetBeans:
1. Abrir el proyecto en NetBeans
2. Hacer clic en `Run` o presionar `F6`

### Usando línea de comandos:
```bash
# Compilar
javac -d bin src/RazzoliniKhiara/*.java src/utilidades/*.java

# Ejecutar
java -cp bin RazzoliniKhiara.Estacionamiento
```

## 📝 Ejemplo de Uso

```
*************************
ESTACIONAMIENTO:
1. Ingresar vehiculo
2. Salida de vehiculo
3. Imprimir listado de vehiculos que salieron
4. Imprimir listado de almacenamiento total (historial)
5. Eliminar vehiculo segun patente
0. Salir
```

Ingrese la patente del vehículo, número de lugar y fechas según corresponda.

## 📚 Clases Principales

### `Estacionamiento.java`
Punto de entrada de la aplicación. Inicializa el menú principal.

### `EstacionamientoApp.java`
Contiene la lógica central del sistema:
- Gestión de dos ArrayLists: `almacenamiento` y `pagados`
- Métodos para ingreso, salida y eliminación de vehículos
- Impresión de reportes

### `Vehiculo.java`
Modelo de datos con:
- `patente`: identificador del vehículo
- `numeroLugar`: ubicación en el estacionamiento
- `fechaIngreso`: timestamp de entrada
- `fechaSalida`: timestamp de salida
- Implementa `Comparable<Vehiculo>` para ordenamiento

### `ValidationException.java`
Excepción personalizada para validaciones de negocio.

### `EntradaSalida.java`
Utilidades para captura segura de datos desde consola.

## ⚙️ Validaciones

- ✓ La fecha de salida no puede ser anterior a la fecha de ingreso
- ✓ Validación de formato de patentes
- ✓ Manejo de excepciones personalizado

## 📌 Notas Importantes

- Los datos se almacenan en memoria y se pierden al cerrar la aplicación
- El sistema permite múltiples vehículos en el mismo lugar
- Los vehículos se ordenan automáticamente por número de lugar

## 👤 Autor

**Razzolini, Khiara**

## 📄 Licencia

Este es un proyecto académico desarrollado como parte de un laboratorio universitario.

---

*Último actualizado: 2026*
