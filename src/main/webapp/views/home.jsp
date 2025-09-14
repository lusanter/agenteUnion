<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Agente AI Institución</title>
    <link href="https://cdn.jsdelivr.net/npm/tailwindcss@2.2.19/dist/tailwind.min.css" rel="stylesheet">
    <link href="style.css" rel="stylesheet">
</head>
<body>
<nav>
    <h1>Agente AI para Institución</h1>
</nav>
<div class="min-h-screen flex items-center justify-center bg-gray-900 px-4 py-8 text-gray-200">
    <div class="bg-gray-800 max-w-4xl w-full rounded-2xl shadow-lg p-8">
        <main>
            <section>
                <h2 class="text-2xl md:text-3xl font-bold text-center mb-4 text-white">
                    Agente Inteligente con RAG para Responder Preguntas sobre una Institución
                </h2>

                <p class="text-center mb-6"><strong>Autores:</strong> Ing. Teófilo Roberto Correa Calle y Lucas Edú Sanchez Calle</p>

                <h3 class="text-xl font-semibold mt-6 text-gray-100">¿Qué hace este Agente IA?</h3>
                <p class="mt-2 text-justify text-gray-300">
                    A diferencia de un chatbot tradicional, este agente inteligente no se limita a respuestas predefinidas. Aprende del contexto, se adapta a los datos disponibles y responde de forma más precisa utilizando tecnologías de punta en Inteligencia Artificial.
                </p>

                <h3 class="text-xl font-semibold mt-6 text-gray-100">Tecnología RAG: Recuperación Aumentada de Generación</h3>
                <p class="mt-2 text-justify text-gray-300">
                    Implementamos la técnica RAG, que combina el poder de los <strong>embeddings vectoriales</strong> para recuperar información relevante y la generación de lenguaje natural para construir respuestas claras y coherentes.
                </p>

                <h3 class="text-xl font-semibold mt-6 text-gray-100">Casos de prueba realistas</h3>
                <p class="mt-2 text-justify text-gray-300">
                    Para validar su funcionamiento, simulamos una base de datos institucional con información de estudiantes, docentes, programas de estudios, entre otros. El agente es capaz de interpretar preguntas como:
                    <em> "¿Cuántos alumnos pertenecen a un determinado programa?"</em> o <em>"¿Qué docentes dictan en el ciclo actual?"</em>
                </p>

                <h3 class="text-xl font-semibold mt-6 text-gray-100">Tecnologías empleadas</h3>
                <p class="mt-2 text-gray-300">Este proyecto se desarrolló usando un stack moderno y eficiente:</p>
                <ul class="list-disc ml-6 mt-2 space-y-1 text-gray-300">
                    <li>Java y Spring Boot, como base para el backend</li>
                    <li>Spring AI y OpenAI API, para la integración con modelos de lenguaje</li>
                    <li>PostgreSQL + pgVector, para almacenar embeddings vectoriales</li>
                    <li>Spring Data JPA, para la persistencia de datos relacionales</li>
                    <li>JSP y TailwindCSS, para una interfaz clara y funcional</li>
                </ul>

                <h3 class="text-xl font-semibold mt-6 text-gray-100">Estructura de datos y diseño relacional</h3>
                <p class="mt-2 text-justify text-gray-300">
                    El sistema se compone de entidades bien definidas como Estudiante, Docente, Curso, Programa de Estudios y más. Además, se incluye una tabla especial llamada <strong>VectorStore</strong> que almacena representaciones vectoriales del conocimiento institucional.
                </p>

                <h3 class="text-xl font-semibold mt-6 text-gray-100">Arquitectura del sistema</h3>
                <p class="mt-2 text-justify text-gray-300">
                    La arquitectura del agente combina lo mejor de los servicios RESTful, la consulta de datos relacionales y la recuperación semántica por vectores. Todo esto converge en una capa de generación natural del lenguaje que permite al usuario interactuar de forma natural con el sistema.
                </p>

                <h3 class="text-xl font-semibold mt-6 text-gray-100">Impacto y proyección</h3>
                <p class="mt-2 text-justify text-gray-300">
                    Este agente inteligente tiene un gran potencial para implementarse en instituciones educativas, permitiendo a alumnos, docentes y administrativos acceder rápidamente a información clave. Su capacidad de comprensión contextual y adaptación a nuevas fuentes de datos lo convierte en una herramienta poderosa para la transformación digital del sector educativo.
                </p>
            </section>
        </main>
    </div>
</div>



<!-- Burbuja flotante -->
<div class="chat-bubble" id="chatToggle">
    <svg viewBox="0 0 24 24">
        <path d="M12 3C7.03 3 3 6.85 3 11.3c0 2.3 1.2 4.4 3.1 5.9L5 21l4.3-1.5c.9.2 1.9.3 2.7.3 4.97 0 9-3.85 9-8.3S16.97 3 12 3z"/>
    </svg>
</div>

<!-- Caja de chat -->
<div class="chat-box" id="chatBox">
    <div class="chat-box-header">Asistente Virtual</div>
    <div class="chat-box-body" id="chatMessages">
        <p><em>Hola 👋 ¿En qué puedo ayudarte?</em></p>
    </div>
    <div class="chat-box-input">
        <input type="text" id="userInput" placeholder="Escribe tu mensaje..." />
        <button onclick="sendMessage()">Enviar</button>
    </div>
</div>
<script src="${pageContext.request.contextPath}/JS/script.js"></script>
</body>
</html>
