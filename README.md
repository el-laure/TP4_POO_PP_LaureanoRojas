# 🚗 Sistema de Gestión de Inventarios de Vehículos

## 🧾 Introducción

Este proyecto implementa una **aplicación en Java basada en Programación Orientada a Objetos (POO)** que permite gestionar un inventario de componentes y vehículos mediante una **interfaz gráfica desarrollada con Swing**.

El sistema permite crear distintos tipos de objetos:

* 🔧 **Motores**
* 🚘 **Carrocerías**
* 🚗 **Vehículos**

Cada vehículo está compuesto por un **motor** y una **carrocería**, y el sistema permite registrar y visualizar los objetos creados mediante una interfaz visual.

Este trabajo práctico fue desarrollado para aplicar conceptos fundamentales de:

✨ Programación Orientada a Objetos
✨ Herencia
✨ Clases abstractas
✨ Composición entre objetos
✨ Uso de colecciones (`ArrayList`)
✨ Desarrollo de interfaces gráficas con **Java Swing**

---

# 🎯 Descripción del sistema

El sistema representa un modelo simple de **inventario de vehículos**.

En este modelo:

🔧 Un **Motor** es un tipo de componente del vehículo
🚘 Una **Carrocería** también es un componente del vehículo
🚗 Un **Vehículo** está compuesto por un motor y una carrocería
📦 Un **Inventario** almacena vehículos de una determinada marca
🖨 Una **Impresora** simula la salida de información en pantalla

Además, el sistema cuenta con una **interfaz gráfica** que permite crear objetos y visualizar sus datos.

---

# 📦 Estructura del proyecto

El proyecto se organiza en distintos **packages** para separar responsabilidades.

```
org.example
│
├── Main
│   └── Main.java
│
├── almacen
│   ├── Componente.java
│   ├── Motor.java
│   ├── Carroceria.java
│   ├── Vehiculo.java
│   └── Inventario.java
│
└── dispositivos
    ├── Impresora.java
    └── Interfaz.java
```

---

# 📊 Diagrama UML de clases

El siguiente diagrama representa las relaciones reales entre las clases del sistema.

```mermaid
classDiagram

class Componente{
    +Integer contador
    +Integer numero
    -float precio
    +Componente(float precio)
    +getPrecio()
}

class Motor{
    +int cantCilindros
    +int cilindrada
}

class Carroceria{
    +String descripcion
    +String color
}

class Vehiculo{
    +int peso
    +Carroceria fabricadoCon
    +Motor parte
    +calcularPrecio()
}

class Inventario{
    +String marca
    +ArrayList~Vehiculo~ item
    +agregar(Vehiculo)
    +listar()
}

class Impresora{
    +imprimir(Object)
}

class Interfaz{
    JFrame
}

class Main{
    main()
}

Componente <|-- Motor
Componente <|-- Carroceria

Vehiculo --> Motor
Vehiculo --> Carroceria

Inventario --> Vehiculo
Inventario --> Impresora

Interfaz --> Motor
Interfaz --> Carroceria
Interfaz --> Vehiculo

Main --> Interfaz
```

---

# 🧩 Descripción de las clases

## 🧱 Componente (Clase Abstracta)

Representa un componente genérico de un vehículo.

### Atributos

```
contador
numero
precio
```

### Características

* Es una **clase abstracta**
* Genera un **identificador incremental automático**
* Define el atributo **precio** común a todos los componentes

Cada vez que se crea un componente, se incrementa el contador.

---

# 🔧 Motor

Representa el **motor de un vehículo**.

### Herencia

```
Motor → Componente
```

### Atributos

```
cantCilindros
cilindrada
```

Estos atributos son **constantes públicas** según lo requerido en la consigna.

---

# 🚘 Carroceria

Representa la **carrocería del vehículo**.

### Herencia

```
Carroceria → Componente
```

### Atributos

```
descripcion
color
```

Estos valores describen el tipo de carrocería y su color.

---

# 🚗 Vehiculo

Representa un vehículo completo.

### Atributos

```
peso
fabricadoCon (Carroceria)
parte (Motor)
```

### Relación

Un vehículo **está compuesto por**:

* un **Motor**
* una **Carrocería**

### Método principal

```
calcularPrecio()
```

Este método calcula el precio del vehículo:

```
precioTotal = (precioMotor + precioCarroceria) * peso
```

---

# 📦 Inventario

Representa el inventario de vehículos de una marca.

### Atributos

```
marca
ArrayList<Vehiculo> item
```

### Métodos

```
agregar(Vehiculo)
listar()
```

El método `listar()` utiliza la clase **Impresora** para mostrar los vehículos almacenados.

---

# 🖨 Impresora

Simula un dispositivo de impresión.

### Método

```
imprimir(Object o)
```

Internamente utiliza:

```java
System.out.println(o);
```

Esto permite imprimir cualquier objeto.

---

# 🖥 Interfaz gráfica

La clase **Interfaz** implementa una **GUI utilizando Swing**.

Componentes utilizados:

📝 **Área de texto**
Permite mostrar las salidas del sistema.

📄 **Campos de texto**
Permiten ingresar los datos de los objetos a crear.

🔘 **Botones radiales**

* Motor
* Carrocería
* Vehículo

Al seleccionar uno, se habilitan los campos correspondientes.

📋 **Lista de selección**

Muestra los objetos creados en el sistema.

🔘 **Botón Crear**

* Crea el objeto seleccionado
* Limpia los campos
* Agrega el objeto a la lista

🔘 **Botón Mostrar**

Muestra en el área de texto el objeto seleccionado en la lista.

---

# ▶️ Funcionamiento del programa

La ejecución comienza en la clase **Main**.

```java
public static void main(String[] args) {
    new Interfaz();
}
```

Esto crea la ventana principal del sistema.

---

# ▶️ Cómo ejecutar el proyecto

1️⃣ Clonar o descargar el repositorio
2️⃣ Abrir el proyecto en un IDE Java (IntelliJ / Eclipse / NetBeans)
3️⃣ Ejecutar la clase **Main**

Al iniciarse el programa se abrirá la **interfaz gráfica del sistema**.

Desde allí se pueden:

* Crear motores
* Crear carrocerías
* Crear vehículos
* Visualizar los objetos generados

---

# 🤖 Uso de inteligencia artificial

Durante el desarrollo del proyecto se utilizó **IA como asistencia para el diseño de la interfaz gráfica en Swing**, principalmente para:

* organizar la estructura visual de la ventana
* definir la disposición de componentes (`BorderLayout`, `GridLayout`)
* mejorar la legibilidad del código

El **modelo conceptual, las clases del dominio y la lógica del sistema fueron desarrollados manualmente** siguiendo las consignas del trabajo práctico.

---

# 📚 Trabajo académico

📘 **Materia:** Paradigmas de Programación
🏫 **Universidad:** Universidad Tecnológica Nacional – Facultad Regional Mendoza
🎓 **Carrera:** Ingeniería en Sistemas de Información

Proyecto desarrollado con fines académicos.
