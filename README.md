# Llanquihue Tour - Sistema de Gestión de Operaciones (EFT)

Prototipo de sistema modular en Java para la agencia de turismo **Llanquihue Tour**, que gestiona las personas vinculadas a su operación (clientes, guías y proveedores), su catálogo de tours y las reservas asociadas, aplicando los principios de la Programación Orientada a Objetos.

## Descripción general

La agencia Llanquihue Tour realizaba sus procesos de forma manual, con información duplicada, sin validación de datos y sin diferenciar formalmente los tipos de personas con las que trabaja. Este prototipo entrega una base técnica modular y reutilizable que resuelve esas problemáticas.

El sistema carga sus datos desde archivos `.txt` externos, valida cada registro (incluido el RUT mediante una excepción personalizada), construye los objetos del dominio y los gestiona en colecciones. Permite listar, buscar y filtrar personas y tours, registrar reservas con cálculo automático de precios y anular la última reserva realizada.

Toda la solución está organizada en paquetes según su responsabilidad, lo que permite escalar el sistema en futuras versiones sin afectar los componentes existentes.

## Estructura de paquetes y clases

```
LlanquihueTourEFT/
├── src/
│   ├── model/                        # Clases del dominio
│   │   ├── Registrable.java          # Interfaz: registrar() y mostrarDatos()
│   │   ├── Persona.java              # Superclase abstracta (implementa Registrable)
│   │   ├── Cliente.java              # Hereda de Persona
│   │   ├── Guia.java                 # Hereda de Persona
│   │   ├── Proveedor.java            # Hereda de Persona
│   │   ├── Rut.java                  # Compuesto en Persona, valida con excepcion
│   │   ├── Direccion.java            # Compuesto en Persona
│   │   ├── Tour.java                 # Implementa Registrable, con sobrecarga
│   │   └── Reserva.java              # Compone Cliente y Tour
│   ├── utils/                        # Utilidades y validaciones
│   │   ├── Validador.java            # Validaciones y digito verificador
│   │   ├── RutInvalidoException.java # Excepcion personalizada
│   │   └── LectorArchivos.java       # Lee los .txt y crea los objetos
│   ├── data/                         # Gestion de colecciones
│   │   ├── GestorPersonas.java       # ArrayList + HashMap + instanceof
│   │   ├── GestorTours.java          # ArrayList y filtrado
│   │   └── GestorReservas.java       # Stack (permite anular la ultima)
│   └── app/
│       └── Main.java                 # Punto de entrada, menu del sistema
├── resources/
│   ├── personas.txt                  # Datos de personas (separados por ;)
│   └── tours.txt                     # Datos de tours (separados por ;)
├── .gitignore
└── README.md
```

## Resumen de las clases principales

- **`model/Registrable`** (interfaz): define `registrar()` y `mostrarDatos()`. Permite tratar personas y tours de forma uniforme en una lista polimórfica.
- **`model/Persona`**: superclase abstracta. Aplica composición (contiene un `Rut` y una `Direccion`), implementa `Registrable` y deja `mostrarDatos()` a cargo de las subclases.
- **`model/Cliente`, `Guia`, `Proveedor`**: heredan de `Persona`, usan `super(...)` y sobrescriben `mostrarDatos()` con `@Override`. `Guia` además sobrescribe `registrar()`.
- **`model/Rut`**: valida formato y dígito verificador (módulo 11) al construirse; si el RUT es inválido lanza `RutInvalidoException`.
- **`model/Direccion`**: calle, ciudad y región. Forma parte de `Persona` por composición.
- **`model/Tour`**: tour del catálogo. Implementa `Registrable` y aplica sobrecarga: `calcularPrecio()` y `calcularPrecio(int cantidadPersonas)`, este último con 10% de descuento desde 4 pasajeros.
- **`model/Reserva`**: asocia un `Cliente` con un `Tour` (composición) y calcula su total.
- **`utils/Validador`**: métodos estáticos de validación. Incluye sobrecarga de `textoValido()`.
- **`utils/RutInvalidoException`**: excepción personalizada del sistema.
- **`utils/LectorArchivos`**: lee los archivos `.txt`, separa los campos con `.split(";")`, valida y construye los objetos. Las líneas inválidas se informan y se descartan sin detener la carga.
- **`data/GestorPersonas`**: mantiene un `ArrayList<Persona>` y un `HashMap<String, Persona>` indexado por RUT para búsqueda directa. Filtra por ciudad y clasifica por tipo con `instanceof`.
- **`data/GestorTours`**: gestiona el catálogo y permite filtrar por tipo.
- **`data/GestorReservas`**: usa un `Stack<Reserva>` para poder anular la última reserva registrada (LIFO).
- **`app/Main`**: menú del sistema y punto de entrada.

## Formato de los archivos de datos

`resources/personas.txt` — 8 campos separados por punto y coma (`;`):

```
tipo;nombre;rut;calle;ciudad;region;extra1;extra2
```

Ejemplo:

```
Cliente;Maria Gonzalez;12345678-5;Av. Lago 123;Llanquihue;Los Lagos;maria.gonzalez@mail.com;Frecuente
Guia;Camila Soto;9876543-3;Calle Volcan 45;Puerto Varas;Los Lagos;Ecoturismo;5
```

El campo `tipo` debe ser `Cliente`, `Guia` o `Proveedor`. Para `Guia`, `extra2` corresponde a los años de experiencia.

`resources/tours.txt` — 4 campos separados por punto y coma (`;`):

```
nombre;tipo;precio;duracionHoras
```

Ejemplo:

```
Ruta Gastronomica del Lago;Gastronomico;35000;4
```

## Funcionalidades del sistema

1. Listar todas las personas cargadas desde archivo.
2. Buscar una persona por su RUT (búsqueda directa mediante `HashMap`).
3. Filtrar personas por ciudad.
4. Ver estadísticas por tipo de persona (clasificación con `instanceof`).
5. Ver el catálogo de tours.
6. Filtrar tours por tipo.
7. Registrar una reserva, con cálculo automático del total y descuento por grupo.
8. Anular la última reserva registrada (`Stack`).
9. Registrar todas las entidades mediante una lista polimórfica `List<Registrable>`.

## Conceptos aplicados

- **Encapsulamiento:** atributos `private` con getters y setters.
- **Composición:** `Persona` contiene `Rut` y `Direccion`; `Reserva` contiene `Cliente` y `Tour`.
- **Herencia:** `Persona` → `Cliente`, `Guia`, `Proveedor`, reutilizando el constructor con `super(...)`.
- **Interfaces:** `Registrable`, implementada por `Persona` y `Tour`.
- **Polimorfismo:** recorrido de `List<Registrable>` donde cada objeto ejecuta su propia versión del método.
- **Sobrescritura y sobrecarga:** `calcularPrecio()` / `calcularPrecio(int)` y `textoValido()` / `textoValido(String, int)`.
- **Validación con excepciones personalizadas:** `RutInvalidoException` con manejo `try-catch`.
- **Colecciones:** `ArrayList`, `HashMap` y `Stack`.
- **Lectura de archivos externos:** `BufferedReader` y separación con `.split(";")`.
- **`toString()`** implementado en todas las clases del dominio.

## Cómo clonar y ejecutar el proyecto

### Clonar el repositorio

```
git clone https://github.com/99slckr/LlanquihueTourEFT.git
cd LlanquihueTourEFT
```

### Desde IntelliJ IDEA

1. Abrir el proyecto en IntelliJ IDEA (**File → Open** y seleccionar la carpeta).
2. Abrir `src/app/Main.java`.
3. Hacer clic en el botón Run junto al método `main`.

> El programa lee los archivos desde `resources/`, por lo que el directorio de trabajo debe ser la carpeta raíz del proyecto (es el valor por defecto en IntelliJ).

### Desde la terminal

Desde la carpeta raíz del proyecto:

```
javac -d out src/model/*.java src/utils/*.java src/data/*.java src/app/*.java
java -cp out app.Main
```

## Requisitos

- JDK 17 o superior.

## Autor

- Autor: Andrés Acuña
- Asignatura: Desarrollo Orientado a Objetos I