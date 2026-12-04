# Manual de usuario

1. Instale JDK 17 o superior.
2. Compile y ejecute con los comandos del README.
3. Use el menú numérico en consola.
4. Registre estudiantes y cree materias antes de intentar inscripciones.
5. Agregue prerrequisitos antes de inscribir materias que los requieran.
6. Cree/consulte aulas para reservar horas. Los días se numeran 0 domingo a 6 sábado; las horas van de 0 a 23.
7. El sistema inicia con cinco edificios de ejemplo. La opción de conexiones permite añadir distancias y la opción de ruta calcula Dijkstra.
8. Registre notas en escala de 0 a 5; el umbral de reprobación del enunciado es menor que 3.0.
9. Para procesamiento por lotes, indique la ruta de un CSV con líneas `idEstudiante,codigoMateria`, sin encabezado.
10. Los datos se eliminan al cerrar el programa: no existe persistencia en archivos o base de datos.

Los errores de validación se muestran en consola. No introduzca un ID de estudiante o código de materia inexistente.
