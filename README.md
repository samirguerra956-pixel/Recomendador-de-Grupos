Recomendador de Grupos de Estudio

Un sistema de escritorio desarrollado en Java que automatiza la formación de grupos de estudio óptimos. El software utiliza modelos de grafos ponderados y
un algoritmo de particionamiento para agrupar estudiantes según la complementariedad de sus competencias académicas y sus coincidencias de horarios.

Características Principales:
* Algoritmo de Particionamiento de Grafos: Calcula el nivel de afinidad entre estudiantes cruzando sus fortalezas con las debilidades del compañero, ponderado por la disponibilidad de bloques de horario comunes
* Agrupamiento Greedy Inteligente: Genera equipos (máximo 4 integrantes) buscando maximizar la afinidad acumulada del grupo.
* Manejo de Casos Borde: Asigna de forma inteligente estudiantes huérfanos o aislados según su mayor afinidad posible o disponibilidad compartida.
* Interfaz Gráfica Intuitiva (Swing)
  * Panel de gestión de estudiantes con validación de datos (CRUD completo).
  * Matriz visual para la carga de horarios semanales (20 bloques distribuidos de Lunes a Viernes).
  * Visualización interactiva de resultados formateados en HTML con desglose de coincidencias y afinidad.
* Precarga de Datos: Incluye un módulo de prueba con datos preexistentes para pruebas rápidas.

 Tecnologías Utilizadas
* Lenguaje: Java (JDK 8+)
* Interfaz Gráfica: Java Swing
* Estructuras de Datos: Grafos en memoria (`List`, `Set`, matrices booleanas para horarios)

Como Instalar:
* Instalar
* Abre IntelliJ IDEA.
* Selecciona File > Open. y navega hasta la carpeta del repositorio clonado.
* Asegúrate de que el SDK del proyecto esté configurado (File > Project Structure > Project > SDK).
