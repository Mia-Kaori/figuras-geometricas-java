# Figuras Geométricas — Java (POO)

Práctica del módulo **Programación** (DAW).  
Cálculo de superficie y volumen de figuras geométricas 3D con color asignado aleatoriamente, usando Programación Orientada a Objetos.

## Enunciado

Se trabaja con tres figuras geométricas: **esfera**, **cilindro** y **ortoedro**. Cada figura tiene color (azul o verde asignado aleatoriamente) y tamaño (pequeña, mediana, grande). Se instancian 3 objetos de cada figura con valores 1, 2 y 3 para sus atributos respectivamente. Los atributos de esferas y cilindros se introducen con setters, y los de ortoedros con constructor. Se muestra la superficie, el volumen y el color de las 9 figuras con precisión de dos decimales.

## Clases

### `Esfera`
- **Atributos:** `color` (boolean), `tamanyo`, `radio`, `altura`
- **Métodos:** `asignarColor()`, `superficie()` — 4πr², `volumen()` — (4/3)πr³, `transformar()` — devuelve "azul" o "verde"

### `Cilindro`
- **Atributos:** `color` (boolean), `tamanyo`, `radio`, `altura`
- **Métodos:** `asignarColor()`, `superficie()` — 2πr(r+h), `volumen()` — πr²h, `transformar()`

### `Ortoedro`
- **Atributos:** `color` (boolean), `tamanyo`, `ancho`, `altura`, `largo`
- **Métodos:** `asignarColor()`, `superficie()` — 2(la+lh+ha), `volumen()` — l·a·h, `transformar()`

### `Main`
- Instancia 3 esferas, 3 cilindros y 3 ortoedros (pequeño, mediano, grande)
- Esferas y cilindros se configuran con setters; ortoedros con constructor
- Muestra superficie, volumen y color de cada figura


## Ejemplo de ejecución

```
La superficie de la esfera pequeña y color azul es: 12.57
El volumen de la esfera pequeña y color azul es: 4.19

La superficie de la esfera mediana y color verde es: 50.27
El volumen de la esfera mediana y color verde es: 33.51

La superficie del cilindro pequeño y color azul es: 12.57
El volumen del cilindro pequeño y color azul es: 3.14

La superficie del ortoedro pequeño y color verde es: 6.0
El volumen de ortoedro pequeño y color verde es: 1.0
```

## Autor

**Kaori** — DAW 2025/2026  
[GitHub](https://github.com/Mia-Kaori)
