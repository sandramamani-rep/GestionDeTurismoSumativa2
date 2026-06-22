# 🧠 Actividad Sumativa 2 – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto

**Nombre completo:** Sandra Mamani
**Carrera:** Analista Programador Computacional
**Sede:** Online / Virtual

---

# 📘 Descripción general del sistema

Este proyecto corresponde a la Actividad Sumativa 2 de la asignatura Desarrollo Orientado a Objetos I. Se trata de un sistema orientado a objetos desarrollado en Java para la agencia de turismo **Llanquihue Tour**, cuyo objetivo es gestionar la información de las personas vinculadas a la organización, aplicando conceptos fundamentales de Programación Orientada a Objetos.

El sistema permite cargar información desde archivos de texto, almacenar los datos en colecciones dinámicas, realizar búsquedas, aplicar filtros y mostrar resultados por consola.

Durante el desarrollo se aplicaron conceptos como:

* Encapsulamiento
* Herencia
* Composición
* Sobrescritura de métodos
* Manejo de excepciones
* Uso de colecciones (ArrayList)
* Lectura de archivos de texto

---

# 🧱 Estructura general del proyecto

```text
src/
├── app/
│   └── Main.java
│
├── model/
│   ├── Persona.java
│   ├── Empleado.java
│   ├── Cliente.java
│   ├── Direccion.java
│   └── Rut.java
│
├── service/
│   ├── EmpleadoService.java
│   └── ClienteService.java
│
├── util/
│   └── LectorArchivo.java
│
├── exception/
│   └── RutInvalidoException.java
│
└── resources/
    ├── empleados.txt
    └── clientes.txt
```

---

# 🏛️ Clases principales

## Persona

Clase base que representa a cualquier persona vinculada a la agencia.

### Atributos

* Rut rut
* String nombre
* String telefono
* String correo
* Direccion direccion
* int edad

---

## Empleado

Hereda de Persona y representa a los trabajadores de la agencia.

### Atributos adicionales

* String cargo
* double sueldo
* String fechaContratacion

---

## Cliente

Hereda de Persona y representa a los clientes registrados.

### Atributos adicionales

* int idCliente
* String pasaporte

---

## Direccion

Representa la dirección física de una persona.

### Atributos

* String calle
* int numero
* String ciudad
* String region

---

## Rut

Clase encargada de almacenar y validar el formato del RUT.

---

## RutInvalidoException

Excepción personalizada utilizada cuando se ingresa un RUT con formato incorrecto.

---

# 🔍 Conceptos de Programación Orientada a Objetos Aplicados

## Encapsulamiento

Todos los atributos fueron declarados como privados y se accede a ellos mediante métodos getter y setter.

## Herencia

Las clases Empleado y Cliente heredan de la clase Persona.

## Composición

La clase Persona está compuesta por objetos de tipo Rut y Direccion.

## Sobrescritura de métodos

Se sobrescriben métodos como:

* mostrarInformacion()
* toString()

## Manejo de excepciones

Se implementó la excepción personalizada RutInvalidoException y manejo de excepciones durante la lectura de archivos.

---

# 📂 Archivos de datos

El sistema utiliza archivos de texto para cargar información automáticamente.

## empleados.txt

Contiene la información de los empleados de la agencia.

## clientes.txt

Contiene la información de los clientes registrados.

Los datos son leídos mediante la clase:

```java
LectorArchivo
```

y almacenados en colecciones dinámicas de tipo:

```java
ArrayList
```

---

# ⚙️ Funcionalidades del sistema

El sistema permite:

* Cargar empleados desde archivo.
* Cargar clientes desde archivo.
* Listar empleados.
* Listar clientes.
* Buscar empleados por RUT.
* Buscar clientes por ID.
* Filtrar empleados por cargo.
* Mostrar resultados por consola.

---

# ⚙️ Instrucciones para ejecutar el proyecto

## Requisitos previos

* Java JDK 17 o superior.
* NetBeans o IntelliJ IDEA.

## Ejecución

1. Clonar el repositorio:

```bash
git clone https://github.com/sandramamani-rep/GestionDeTurismoSumativa2.git
```

2. Abrir el proyecto en NetBeans o IntelliJ IDEA.

3. Verificar que los archivos:

```text
empleados.txt
clientes.txt
```

se encuentren dentro de la carpeta resources.

4. Ejecutar la clase:

```java
Main.java
```

ubicada en el paquete:

```text
app
```

5. Utilizar el menú disponible en consola.

---

# 📌 Ejemplo de uso

```text
===== GESTIÓN AGENCIA DE TURISMO =====

1. Listar empleados
2. Listar clientes
3. Buscar empleado por RUT
4. Buscar cliente por ID
5. Filtrar empleados por cargo
6. Salir
```

---

# 📂 Repositorio GitHub

Repositorio:

https://github.com/sandramamani-rep/GestionDeTurismoSumativa2

Fecha de entrega:

22/06/2026

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Desarrollo Orientado a Objetos I
