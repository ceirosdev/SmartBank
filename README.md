# 🏦 SmartBank

**SmartBank** es una aplicación de escritorio para la gestión bancaria, desarrollada en Java mediante JavaFX. El proyecto permite administrar clientes, crear diferentes tipos de cuentas bancarias y realizar operaciones financieras básicas a través de una interfaz gráfica.

El proyecto tiene un propósito académico y está orientado a poner en práctica los fundamentos de la **Programación Orientada a Objetos (POO)**, así como el patrón arquitectónico **Modelo-Vista-Controlador (MVC)**.

---

## 📑 Índice

- [Características principales](#-características-principales)
- [Tipos de cuentas](#-tipos-de-cuentas)
- [Tecnologías utilizadas](#-tecnologías-utilizadas)
- [Arquitectura del proyecto](#-arquitectura-del-proyecto)
- [Estructura de directorios](#-estructura-de-directorios)
- [Conceptos de programación orientada a objetos](#-conceptos-de-programación-orientada-a-objetos)
- [Requisitos previos](#-requisitos-previos)
- [Instalación y ejecución](#-instalación-y-ejecución)
- [Pruebas unitarias](#-pruebas-unitarias)
- [Consideraciones y limitaciones](#-consideraciones-y-limitaciones)

---

## 🚀 Características principales

SmartBank incorpora las siguientes funcionalidades:

- **Gestión de clientes:** registro y consulta de clientes mediante sus datos personales.
- **Gestión de cuentas:** creación y consulta de cuentas bancarias asociadas a cada cliente.
- **Ingresos:** incorporación de dinero al saldo de una cuenta.
- **Retiradas:** extracción de dinero respetando las condiciones y límites de cada cuenta.
- **Consulta de saldos:** visualización del saldo disponible de las cuentas.
- **Transferencias:** envío de dinero entre cuentas bancarias.
- **Gestión de comisiones:** aplicación manual de las comisiones mensuales correspondientes.
- **Gestión de intereses:** aplicación manual de los intereses anuales de las cuentas que corresponda.
- **Informes:** consulta de estadísticas básicas, como el número de clientes, cuentas registradas y contador de cuentas creadas.

---

## 💳 Tipos de cuentas

La aplicación contempla tres modalidades de cuentas bancarias, cada una con sus propias condiciones:

| Tipo de cuenta | Comisión mensual | Interés / Bonificación | Descubierto máximo |
|---|---:|---:|---:|
| Cuenta corriente | 5 € | 0 % | 200 € |
| Cuenta de ahorro | 2 € | 3 % anual | 0 € |
| Cuenta joven | 0 € | 1 % | 0 € |

### Cuenta corriente

- Comisión mensual de 5 €.
- Permite un saldo negativo de hasta 200 €.
- No genera intereses.

### Cuenta de ahorro

- Comisión mensual de 2 €.
- Genera un interés anual del 3 %.
- No permite descubiertos.

### Cuenta joven

- Sin comisión mensual.
- Bonificación del 1 %.
- Dirigida a titulares de entre 18 y 25 años.
- No permite descubiertos.

---

## 🛠️ Tecnologías utilizadas

| Tecnología | Versión / Uso |
|---|---|
| Java | 26 |
| JavaFX | 26.0.2 |
| Gradle | 9.4.1 |
| FXML | Definición de interfaces gráficas |
| JUnit | 5.12.1 |
| ControlsFX | Componentes adicionales para JavaFX |
| BootstrapFX | Estilos visuales para JavaFX |
| IntelliJ IDEA | Entorno de desarrollo |

---

## 🏗️ Arquitectura del proyecto

SmartBank utiliza el patrón arquitectónico **Modelo-Vista-Controlador (MVC)** para separar las responsabilidades de la aplicación y facilitar su organización y mantenimiento.

### Model (Modelo)

Contiene las entidades del dominio bancario y la lógica de negocio.

Entre sus principales clases se encuentran:

- `Banco`: administra los clientes y coordina las operaciones bancarias.
- `Cliente`: representa a los clientes y gestiona sus cuentas.
- `Cuenta`: clase abstracta que define el comportamiento común de las cuentas bancarias.
- `CuentaCorriente`: implementa las particularidades de las cuentas corrientes.
- `CuentaAhorro`: implementa las particularidades de las cuentas de ahorro.
- `CuentaJoven`: implementa las particularidades de las cuentas jóvenes.
- `OperacionesBancarias`: interfaz que define las operaciones bancarias básicas.
- `Rentable`: interfaz que define el comportamiento relacionado con los intereses.

### View (Vista)

Contiene las interfaces gráficas desarrolladas mediante JavaFX y FXML.

Las vistas se encargan de presentar la información y proporcionar los elementos visuales necesarios para interactuar con la aplicación.

### Controller (Controlador)

Gestiona la interacción entre las vistas y el modelo.

Recibe las acciones del usuario, invoca las operaciones correspondientes del modelo y actualiza la interfaz gráfica.

---

## 📂 Estructura de directorios

La organización principal del proyecto es la siguiente:

```text
Bank/
│
├── gradle/
│   └── wrapper/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── module-info.java
│   │   │   └── org/
│   │   │       └── ceirosdev/
│   │   │           └── bank/
│   │   │               └── bank/
│   │   │                   ├── controller/
│   │   │                   │   ├── ClientesController.java
│   │   │                   │   ├── CuentasController.java
│   │   │                   │   ├── HeaderController.java
│   │   │                   │   ├── InformesController.java
│   │   │                   │   ├── InicioController.java
│   │   │                   │   ├── MainController.java
│   │   │                   │   ├── OperacionesController.java
│   │   │                   │   ├── SidebarController.java
│   │   │                   │   └── TransferenciasController.java
│   │   │                   │
│   │   │                   ├── model/
│   │   │                   │   ├── Banco.java
│   │   │                   │   ├── Cliente.java
│   │   │                   │   ├── Cuenta.java
│   │   │                   │   ├── CuentaAhorro.java
│   │   │                   │   ├── CuentaCorriente.java
│   │   │                   │   ├── CuentaJoven.java
│   │   │                   │   ├── OperacionesBancarias.java
│   │   │                   │   └── Rentable.java
│   │   │                   │
│   │   │                   ├── Launcher.java
│   │   │                   └── SmartBankApplication.java
│   │   │
│   │   └── resources/
│   │       └── org/
│   │           └── ceirosdev/
│   │               └── bank/
│   │                   └── bank/
│   │                       └── view/
│   │                           ├── components/
│   │                           │   ├── header.fxml
│   │                           │   └── sidebar.fxml
│   │                           │
│   │                           ├── pages/
│   │                           │   ├── clientes-view.fxml
│   │                           │   ├── cuentas-view.fxml
│   │                           │   ├── informes-view.fxml
│   │                           │   ├── inicio-view.fxml
│   │                           │   ├── operaciones-view.fxml
│   │                           │   └── transferencias-view.fxml
│   │                           │
│   │                           └── main-view.fxml
│   │
│   └── test/
│       └── java/
│           └── org/
│               └── ceirosdev/
│                   └── bank/
│                       └── bank/
│                           └── model/
│                               └── BancoTest.java
│
├── .gitignore
├── build.gradle.kts
├── gradlew
├── gradlew.bat
└── settings.gradle.kts
```

---

## 🧠 Conceptos de programación orientada a objetos

El desarrollo de SmartBank permite aplicar y demostrar diferentes conceptos fundamentales de la programación orientada a objetos:

- **Encapsulamiento:** protección de los atributos mediante modificadores de acceso y métodos de consulta.
- **Herencia:** reutilización de atributos y comportamientos mediante la jerarquía de clases de cuentas.
- **Abstracción:** definición de la clase abstracta `Cuenta`.
- **Polimorfismo:** tratamiento de los diferentes tipos de cuentas mediante referencias de su clase base.
- **Interfaces:** definición de contratos mediante `OperacionesBancarias` y `Rentable`.
- **Sobrecarga:** utilización de métodos y constructores con diferentes parámetros.
- **Sobrescritura:** redefinición de métodos heredados mediante `@Override`.
- **Constructores:** inicialización de objetos y validación de sus datos.
- **this y super:** acceso a miembros de la propia instancia y reutilización de constructores de las clases padre.
- **Miembros estáticos:** utilización de atributos y métodos compartidos, como el contador de cuentas.
- **Relaciones entre objetos:** asociación entre bancos, clientes y cuentas.
- **Colecciones:** almacenamiento y gestión de elementos mediante `ArrayList`.
- **Manejo de excepciones:** control de situaciones inválidas durante las operaciones y validaciones.

---

## ⚙️ Requisitos previos

Para ejecutar el proyecto se necesita:

- JDK 26 instalado.
- IntelliJ IDEA (recomendado).
- Git para clonar el repositorio.
- Acceso a una terminal compatible con los comandos de Gradle Wrapper.

No es necesario instalar Gradle manualmente, ya que el proyecto incluye su propio Gradle Wrapper.

---

## 📥 Instalación y ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/ceirosdev/SmartBank.git
```

### 2. Acceder al directorio

```bash
cd SmartBank
```

### 3. Compilar el proyecto

En Windows PowerShell:

```powershell
.\gradlew.bat clean build
```

Este comando limpia los archivos generados anteriormente, compila el proyecto y ejecuta las tareas de verificación configuradas en Gradle.

### 4. Ejecutar las pruebas unitarias

```powershell
.\gradlew.bat clean test
```

Permite ejecutar las pruebas automatizadas del proyecto.

### 5. Ejecutar la aplicación

```powershell
.\gradlew.bat run
```

Este comando inicia la aplicación SmartBank mediante Gradle.

También es posible importar el proyecto directamente desde IntelliJ IDEA utilizando el archivo `build.gradle.kts`.

---

## 🧪 Pruebas unitarias

SmartBank incorpora pruebas automatizadas mediante **JUnit 5**.

Las pruebas se centran principalmente en comprobar el comportamiento de la lógica bancaria, incluyendo:

- Transferencias correctas entre cuentas.
- Rechazo de transferencias cuando no existen fondos suficientes.
- Validación de cuentas inexistentes.
- Control del límite de descubierto de las cuentas corrientes.
- Aplicación de comisiones mensuales.
- Cálculo y aplicación de intereses.
- Validación de operaciones ante cantidades que provocarían resultados numéricos no válidos.

Para ejecutar las pruebas:

```powershell
.\gradlew.bat test
```

Los informes de ejecución se generan en:

```text
build/reports/tests/test/index.html
```

---

## ⚠️ Consideraciones y limitaciones

SmartBank es un proyecto académico desarrollado con fines didácticos. No está diseñado para gestionar operaciones bancarias reales ni para utilizarse en entornos de producción.

Algunas consideraciones técnicas:

- Los importes se gestionan mediante el tipo primitivo `double` como simplificación académica. En sistemas financieros reales sería recomendable utilizar `BigDecimal`.
- No se ha implementado persistencia en una base de datos. Los datos se mantienen en memoria durante la ejecución de la aplicación.
- No se han incorporado mecanismos de sincronización para operaciones bancarias concurrentes. La lógica actual está planteada para su ejecución desde el hilo de aplicación de JavaFX.
- La aplicación no incorpora autenticación, autorización ni mecanismos de seguridad propios de una plataforma bancaria real.
- La aplicación de comisiones e intereses se realiza manualmente desde la interfaz, no mediante procesos automáticos programados.

---

## 📌 Objetivo académico

El objetivo principal de SmartBank es consolidar los conocimientos de Java y programación orientada a objetos mediante el desarrollo de una aplicación funcional que integra lógica de negocio, interfaces gráficas y pruebas unitarias.

El proyecto sirve como ejercicio práctico de organización del código, separación de responsabilidades y aplicación de buenas prácticas básicas de desarrollo de software.

---

**SmartBank** · Proyecto académico desarrollado en Java y JavaFX.