# Programación Móvil – Segundo Parcial  
## Gestión de Reservas de Hotel

Este proyecto corresponde al **segundo desempeño evaluativo** de la materia **Programación Móvil**, desarrollado en **Android Studio** utilizando **Java**, **Gradle** y **SQLite** como base de datos local.

La aplicación permite gestionar reservas de habitaciones de hotel, realizando cálculos automáticos, validaciones y navegación entre actividades.

---

## 🎯 Objetivo del Proyecto

Desarrollar una aplicación Android que permita:

- Registrar reservas de hotel
- Calcular el total a pagar según tipo de habitación y cantidad de noches
- Buscar reservas por DNI
- Visualizar un comprobante de reserva en un segundo Activity

---

## 🛠️ Tecnologías Utilizadas

- Android Studio  
- Java  
- SQLite  
- Gradle  
- XML (Layouts)  

---

## 📋 Funcionalidades Implementadas

### 🏨 Gestión de Reservas
- Registro de reservas con los siguientes datos:
  - Nombre del huésped
  - DNI
  - Email
  - Tipo de habitación
  - Cantidad de noches
  - Total a pagar
- Almacenamiento de la información en una base de datos local (SQLite)

### 🧮 Cálculo del Total
- El total a pagar se calcula en base a:
  - Tipo de habitación seleccionada (RadioButtons)
  - Cantidad de noches ingresadas

### 🔍 Búsqueda por DNI
- Permite buscar una reserva existente ingresando el DNI
- Muestra automáticamente los datos del huésped si el registro existe

### 🧾 Comprobante de Reserva
- Visualización del comprobante en un segundo Activity
- Muestra:
  - Nombre del huésped
  - Email
  - Tipo de habitación
  - Total a pagar
- Botón para regresar al MainActivity
- Nombre del desarrollador al pie de la pantalla en color violeta

### 🧹 Limpieza de Campos
- Botón para limpiar todos los campos del formulario y dejar la pantalla en su estado inicial

---

## ✅ Validaciones Aplicadas

- No se permite registrar una reserva con campos vacíos
- No se permite realizar una búsqueda sin ingresar el DNI
- Se muestran mensajes informativos mediante **Toast** ante errores o acciones exitosas

---

## ⭐ Funcionalidades Extra

- Toast informativo en cada acción:
  - Registrar
  - Buscar
  - Limpiar
- Mensajes de error ante validaciones incorrectas
- Imagen de la habitación en el comprobante
- Botón de regreso al MainActivity

---

## 📊 Criterios de Evaluación Cubiertos

- Cálculo correcto del total a pagar  
- Registro y búsqueda de reservas  
- Validaciones de campos  
- Limpieza de formulario  
- Segundo Activity con comprobante  
- Uso correcto de Layouts, RadioButtons e ImageButtons  

---

## 📊 Criterios de evaluación

Puntaje total: **100 puntos**

| Funcionalidad                                   | Puntaje |
|-----------------------------------------------|---------|
| Cálculo del total a pagar                     | 15%     |
| Limpieza de campos                            | 10%     |
| Registro de reserva                           | 25%     |
| Búsqueda por DNI                              | 20%     |
| Validaciones de campos                        | 10%     |
| Comprobante en segundo Activity               | 20%     |

---

## 👩‍💻 Desarrollado por

**Mica**  
Tecnicatura en Desarrollo de Software  
Materia: Programación Móvil

---

- 🐱‍💻 GitHub: https://github.com/micaelacaamano  
- 💼 LinkedIn: https://www.linkedin.com/in/micacaam/
