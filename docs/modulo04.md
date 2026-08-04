# Módulo 04 - Estructura `switch`

## Objetivo

Aprender a utilizar la estructura `switch` para seleccionar una acción entre varias opciones posibles.

---

## Sintaxis básica

```java
switch (variable) {

    case valor1:
        // Instrucciones
        break;

    case valor2:
        // Instrucciones
        break;

    default:
        // Se ejecuta si ningún caso coincide
}
```

---

## Componentes de `switch`

### `switch`

Evalúa el valor de una variable para compararlo con diferentes opciones.

---

### `case`

Representa cada posible valor que puede tomar la variable.

```java
case 1:
```

---

### `break`

Finaliza la ejecución del caso actual y evita que continúe ejecutando los siguientes casos (fall-through).

```java
break;
```

---

### `default`

Se ejecuta cuando ninguno de los casos coincide con el valor ingresado.

```java
default:
    System.out.println("Opción no válida.");
```

---

## Tipos de datos utilizados

En este módulo se utilizó `switch` con:

- `int`
- `String`

---

## Lo aprendido

- Utilizar la estructura `switch`.
- Comprender el funcionamiento de `case`.
- Utilizar correctamente `break`.
- Emplear `default` para manejar opciones no válidas.
- Trabajar con `switch` usando números y cadenas de texto.
- Entender el concepto de **fall-through** cuando no se utiliza `break`.

---

## Buenas prácticas

- Utilizar `switch` cuando se comparan varias opciones de un mismo valor.
- Colocar siempre un `break` al finalizar cada `case`, salvo cuando se busque intencionalmente el comportamiento de _fall-through_.
- Incluir un bloque `default` para manejar entradas inesperadas.
- Escribir mensajes claros para el usuario.

---

## Ejercicios realizados

- Ejercicio 01 - Días de la semana.
- Ejercicio 02 - Menú de opciones.
- Ejercicio 03 - Meses del año.
- Ejercicio 04 - Navegadores web.
- Ejercicio 05 - Calificaciones por letra.

---

## Errores comunes

- Olvidar el `break`, provocando el comportamiento de _fall-through_.
- Confundir `switch` con `if`; `switch` es más adecuado cuando se comparan valores exactos, mientras que `if` es mejor para condiciones, rangos y expresiones lógicas.
- Olvidar incluir un `default`.
- Escribir un valor distinto al esperado al trabajar con `String`, ya que la comparación distingue entre mayúsculas y minúsculas.

---

## Conclusión

La estructura `switch` permite organizar de forma clara y sencilla programas que deben elegir entre varias opciones posibles. Su uso mejora la legibilidad del código cuando todas las decisiones dependen del mismo valor.
