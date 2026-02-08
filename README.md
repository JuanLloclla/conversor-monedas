# 💱 Conversor de Monedas en Java

Este repositorio contiene el proyecto **Conversor de Monedas**, desarrollado como **proyecto desafío** del curso **"Practicando con Java: Challenge Conversor de Monedas"**, perteneciente a la formación **Java Orientado a Objetos G9 – Oracle Next Education (ONE)** en conjunto con **Alura Latam**.

El proyecto tiene como objetivo aplicar de forma práctica el **consumo de APIs HTTP**, la manipulación de datos en formato **JSON** y el uso de la biblioteca **Gson**, integrando estos conceptos dentro de una aplicación Java con enfoque en **Programación Orientada a Objetos (POO)**.

---

## 🎯 Objetivo del proyecto

El objetivo principal del Conversor de Monedas es permitir la conversión de montos entre distintas divisas utilizando **tasas de cambio en tiempo real**, obtenidas desde una API externa.

Con este desafío se busca:

* Consumir una **API REST** desde Java
* Convertir datos JSON a objetos Java
* Aplicar principios de **POO**
* Implementar un **menú interactivo por consola**
* Manejar errores básicos durante la ejecución

---

## 🚀 Funcionalidades

* Conversión de monedas en tiempo real
* Consumo de API externa (**ExchangeRate-API**)
* Parseo de JSON utilizando **Gson**
* Menú interactivo por consola
* Manejo básico de errores
* Separación de responsabilidades en la arquitectura

### 💱 Monedas disponibles

* USD ⇄ ARS (Dólar ↔ Peso argentino)
* USD ⇄ BRL (Dólar ↔ Real brasileño)
* USD ⇄ COP (Dólar ↔ Peso colombiano)

---

## 🧠 Conceptos aplicados

Durante el desarrollo del proyecto se aplicaron los siguientes conceptos:

* **Consumo de APIs HTTP** con `HttpClient`
* **Manipulación de JSON**
* **Serialización y deserialización** con Gson
* Uso de **record** para modelos de datos inmutables
* **Separación de responsabilidades**
* Manejo de entrada de usuario por consola

---

## 🧱 Estructura del proyecto

```text
com.alura.conversormonedas
│
├── Principal.java        # Punto de entrada de la aplicación
├── Conversor.java        # Lógica del menú y conversiones
├── ConsultaMoneda.java   # Consumo de la API y parseo JSON
└── Moneda.java           # Record que modela la respuesta de la API
```

---

## 📦 Modelo de datos

El proyecto utiliza un **record** para representar la respuesta de la API:

```java
public record Moneda(
    String result,
    String base_code,
    Map<String, Double> conversion_rates
) {}
```

Este modelo permite acceder fácilmente a los valores de conversión mediante los códigos de moneda estándar (ISO 4217).

---

## ▶️ Ejecución del proyecto

1. Clonar este repositorio
2. Asegurarse de tener **Java 17 o superior** instalado
3. Agregar la dependencia de **Gson** al proyecto
4. Ejecutar la clase `Principal`

---

## 🖥️ Ejecución del programa

A continuación se muestra un ejemplo de la ejecución del conversor de monedas desde la consola, donde se realiza una conversión de **USD a BRL** utilizando tasas de cambio en tiempo real obtenidas desde la API.

<img width="427" height="396" alt="Captura de pantalla 2026-02-08 161633" src="https://github.com/user-attachments/assets/beac9c4f-e9c8-4b01-ae65-f6c74c2e7223" />


---

## 🛠️ Tecnologías utilizadas

* **Lenguaje:** Java 17+
* **Biblioteca JSON:** Gson
* **Cliente HTTP:** `java.net.http.HttpClient`
* **API externa:** ExchangeRate-API
* **Paradigma:** Programación Orientada a Objetos

---

## 📚 Formación

* **Curso:** Practicando con Java: Challenge Conversor de Monedas
* **Proyecto:** Conversor de Monedas
* **Programa:** Oracle Next Education (ONE)
* **Ruta:** Java Orientado a Objetos
* **Grupo:** G9

---

✍️ *Proyecto desafío desarrollado con fines educativos como parte de la consolidación del consumo de APIs y el manejo de JSON en Java.*

**Autor:** Juan Lloclla
