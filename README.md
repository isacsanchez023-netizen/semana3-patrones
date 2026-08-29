# Ae2 | Implementación Comparativa de Patrones de Diseño

**Autor:** Isac Sanchez
**Asignatura:** Diseño de Software - UCOM0310
**Semana:** 3

## Descripción del Proyecto
Este repositorio contiene la implementación y comparación técnica de dos patrones creacionales aplicados al Sistema de Gestión de Tutorías:
1. **Factory Method:** Se utilizó para desacoplar la creación de diferentes mecanismos de notificación (Email, Push, SMS y Teams).
2. **Builder:** Se implementó para solucionar la construcción compleja de una `Reserva`, diferenciando parámetros obligatorios de opcionales mediante una *Fluent API* y validaciones previas a la instanciación.

## Diagramas UML
La correspondencia entre el diseño y este código se puede verificar en los diagramas adjuntos:
* [Diagrama de Factory Method](docs/factory-method.png)
* [Diagrama de Builder](docs/builder.png)

## Compilación y Ejecución
Para compilar y verificar que la estructura es correcta, ejecute:
```bash
mvn clean compile