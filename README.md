# ThingSpeak IoT Monitor

Aplicación de escritorio desarrollada en Java que permite enviar y consultar datos de una plataforma IoT mediante la API REST de ThingSpeak.

El proyecto simula un sistema de monitorización de estabilidad cognitiva donde se registran diferentes métricas y se almacenan en un canal de ThingSpeak para su posterior consulta.

---

## Características

- Interfaz gráfica desarrollada con Java Swing.
- Comunicación con la API REST de ThingSpeak.
- Envío de datos al canal IoT.
- Consulta del último registro almacenado.
- Generación automática de datos de ejemplo.
- Validación de los datos introducidos por el usuario.

---

## Tecnologías utilizadas

- Java
- Java Swing
- HTTP REST API
- ThingSpeak

---

## Métricas monitorizadas

- Carga cognitiva
- Nivel de coherencia
- Intensidad emocional
- Latencia de inferencia
- Consumo energético

---

## Estructura del proyecto

```

│
├── src/
│   ├── thingspeak/
│        └── ThingSpeakApp.java
├── .gitignore
├── LICENSE
└── README.md   

```

---

## Ejecución

1. Clonar el repositorio.

2. Abrir el proyecto con IntelliJ IDEA o cualquier IDE compatible con Java.

3. Ejecutar la clase:

```
Main.java
```

---

## Funcionamiento

La aplicación permite:

- Generar una muestra simulada.
- Enviar los datos al canal de ThingSpeak.
- Consultar el último registro almacenado.
- Visualizar la respuesta de la API.

---

## Nota

Las claves de acceso a ThingSpeak utilizadas durante el desarrollo deben sustituirse por credenciales propias antes de utilizar la aplicación.