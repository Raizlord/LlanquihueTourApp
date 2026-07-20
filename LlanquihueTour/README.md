# Llanquihue Tour

## Descripción general

Llanquihue Tour es un prototipo de sistema desarrollado en Java que permite gestionar las principales entidades de una agencia turística ubicada en la Región de Los Lagos.

El proyecto fue desarrollado aplicando los principios fundamentales de la Programación Orientada a Objetos (POO), implementando encapsulamiento, herencia, composición, polimorfismo, colecciones e interfaces.

El sistema permite representar clientes, proveedores, guías turísticos, tours y reservas, utilizando archivos de texto como fuente de datos para cargar la información y convertirla en objetos dentro del sistema.

Este prototipo busca entregar una base modular y reutilizable para futuras versiones de un sistema de gestión turístico más completo.

---

# Estructura del proyecto

El proyecto se encuentra organizado mediante paquetes según la responsabilidad de cada componente:

```text
src
│
├── app
│   └── Main.java
│
├── model
│   ├── Persona.java
│   ├── Cliente.java
│   ├── Proveedor.java
│   ├── GuiaTuristico.java
│   ├── Direccion.java
│   ├── Rut.java
│   ├── Tour.java
│   ├── RutaGastronomica.java
│   ├── PaseoLacustre.java
│   ├── Excursion.java
│   └── Reserva.java
│
├── data
│   ├── GestorPersonas.java
│   ├── GestorTours.java
│   └── GestorReservas.java
│
├── utils
│   └── LectorArchivos.java
│
├── interfaces
│   └── Registrable.java
│
└── exceptions
    └── RutInvalidoException.java
```

# Clases principales

## Modelo (`model`)

### Persona

Clase abstracta que representa la información común de las personas del sistema.

Contiene datos como:
- Nombre.
- RUT.
- Dirección.
- Teléfono.
- Correo.

Es utilizada como clase base para otras entidades mediante herencia.

---

### Cliente

Representa a los clientes de Llanquihue Tour.

Características:
- Identificador de cliente.
- Sistema de puntos.
- Estado de cliente frecuente.

Implementa la interfaz `Registrable`.

---

### Proveedor

Representa proveedores asociados a la agencia turística.

Permite modelar empresas externas que colaboran con los servicios ofrecidos.

Implementa la interfaz `Registrable`.

---

### GuiaTuristico

Representa a los guías turísticos disponibles para los servicios.

Permite almacenar información relacionada con la experiencia y especialidad del guía.

Implementa la interfaz `Registrable`.

---

### Tour

Clase abstracta que representa un servicio turístico.

Contiene información general:
- ID.
- Nombre.
- Descripción.
- Precio.
- Duración.
- Cupos disponibles.

Posee clases hijas mediante herencia:

- `RutaGastronomica`
- `PaseoLacustre`
- `Excursion`

---

### Reserva

Representa una reserva realizada por un cliente para un determinado tour.

Utiliza composición al almacenar:

- Un cliente.
- Un tour.
- Una fecha.
- Cantidad de personas.

Implementa la interfaz `Registrable`.

---

# Interfaces

## Registrable

Interfaz utilizada para definir comportamientos comunes entre entidades que pueden ser registradas dentro del sistema.

Métodos principales:

```java
void registrar();

String mostrarDatos();

Es implementada por:

-Cliente.
-Proveedor.
-GuiaTuristico.
-Reserva.

---

Gestión de datos
GestorPersonas

Administra una colección de personas mediante:

ArrayList<Registrable>

Permite:

-Agregar personas.
-Mostrar registros.
-Consultar cantidad almacenada.

---

GestorTours

Administra los diferentes tipos de tours mediante:

ArrayList<Tour>

Permite almacenar objetos de diferentes clases hijas utilizando polimorfismo.

---

GestorReservas

Administra las reservas realizadas dentro del sistema.

Permite:

Registrar reservas.
Mostrar reservas.
Consultar cantidad de reservas.

---

Lectura de archivos

El sistema utiliza archivos .txt como fuente de datos:

resources
│
├── clientes.txt
├── tours.txt
└── reservas.txt

La clase LectorArchivos se encarga de:

-Leer información almacenada.
-Validar datos.
-Crear objetos del sistema.
-Relacionar clientes con tours dentro de las reservas.

---

## Requisitos

Para ejecutar el proyecto se necesita:

Java JDK 17 o superior.
IntelliJ IDEA u otro IDE compatible con Java.

---

## Ejecución del proyecto
Clonar el repositorio:
git clone https://github.com/Raizlord/LlanquihueTourApp.git
Abrir el proyecto en IntelliJ IDEA.
Verificar que los archivos dentro de la carpeta resources estén disponibles.
Ejecutar:
src/app/Main.java

El sistema cargará los archivos de prueba y mostrará la información registrada en consola.

---

## Tecnologías utilizadas
-Java.
-Programación Orientada a Objetos.
-ArrayList.
-Manejo de archivos .txt.
-Excepciones personalizadas.
-Interfaces.

---

## Autor

Tomás Guzmán Vilches

** Semana 9: Evaluación final transversal – Programación Orientada a Objetos.**

