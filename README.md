# 🍽️ Simulación de un Restaurante con Hilos en Java

## 📌 Introducción
Este proyecto es una práctica académica sobre el uso de **hilos en Java**.  
El objetivo es demostrar cómo varias tareas pueden ejecutarse de manera **concurrente** dentro de un programa, utilizando como ejemplo la simulación de un restaurante donde varios meseros atienden mesas al mismo tiempo.  

Este trabajo fue realizado en el marco de la asignatura **Lenguaje de Programación I**, empleando conceptos de **programación concurrente** y la clase `Thread` de Java.

---

## 👥 Integrantes
- **Sebastián Bohórquez**  
- **Juan Diego Montiel**  

---

## ⚙️ Descripción del Programa
En el programa:  
- Cada **mesero** se implementa como un **hilo (Thread)**.  
- Cada hilo atiende un número determinado de mesas.  
- Los meseros trabajan **en paralelo**, lo que representa la concurrencia.  
- Al finalizar, el programa principal espera a que todos los hilos terminen y luego imprime el mensaje de cierre del restaurante.

---

## 🛠️ Métodos de Thread Utilizados
1. **`start()`** → Inicia la ejecución del hilo.  
2. **`run()`** → Define la tarea que realiza cada hilo (atender mesas).  
3. **`sleep(ms)`** → Simula el tiempo que tarda el mesero en atender cada mesa.  
4. **`getName()`** → Devuelve el nombre del hilo (ejemplo: Mesero 1).  
5. **`setPriority()`** → Permite cambiar la prioridad de ejecución de los hilos.  
6. **`join()`** → Hace que el programa principal espere a que todos los hilos terminen antes de continuar.  

---

## 📂 Estructura del Proyecto
