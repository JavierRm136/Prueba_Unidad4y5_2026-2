# Respuestas

**Estudiante:**

## Desafío 1: Casos de prueba
**Defecto 1:**  Tiempo gratis no incluye el minuto 15, esto ocurre porque en `ParkingFeeCalculator.java`
la condición para los tres tipos de vehículo era `(minutes < 15)` en vez de `(minutes <= 15)`. Esto 
provocaba que una estadia de exactamente 15 minutos pasara al bloque `else` y cobrara 1 hora completa en vez de `$0`,
**Corrección**: Se reemplazó `minutes < 15` por `minutes <= 15` en los tres bloques (`CAR`, `MOTORCYCLE` y `PICKUP`).

**Defecto 2:** Tope diario incorrecto para `MOTORCYCLE` (`TC16`, `TC21`)
**Causa**: En `ParkingFeeCalculator.java` para el tipo `MOTORCYCLE` el tope estaba definido en `9600` en lugar de `4800`,
incumpliendo la Regla 4. Al superar las 8 horas, se cobraba hasta `$9.600`
**Corrección**: Se cambió la comparación y asignación del tope de `MOTORCYCLE` de `9600` a `4800`.

## Desafío 2: Caja blanca

(img/Grafo_prueba4y5.jpeg se encuentra la imagen del grafo)

### Lista de Nodos (`N = 10`)
- **Nodo 1** *(predicado)*: `penalty = 0; if (excessMinutes > 0)`
- **Nodo 2**: `penalty = 5000;`
- **Nodo 3** *(predicado)*: `excessMinutes > 60` (1.ª parte del `while`)
- **Nodo 4** *(predicado)*: `penalty < 20000` (2.ª parte del `while`, por cortocircuito `&&`)
- **Nodo 5**: `penalty += 3000; excessMinutes -= 60;`
- **Nodo 6** *(predicado)*: `if (reservedZone)`
- **Nodo 7**: `penalty += 10000;`
- **Nodo 8** *(predicado)*: `else if (repeatOffender)`
- **Nodo 9**: `penalty += 4000;`
- **Nodo 10** *(fin)*: `return penalty;`

### Lista de Aristas (`E = 14`)
1. `1 → 2` (`True`: `excessMinutes > 0`)
2. `1 → 10` (`False`: `excessMinutes <= 0`)
3. `2 → 3`
4. `3 → 4` (`True`: `excessMinutes > 60`)
5. `3 → 6` (`False`: `excessMinutes <= 60`)
6. `4 → 5` (`True`: `penalty < 20000`)
7. `4 → 6` (`False`: `penalty >= 20000`)
8. `5 → 3` *(vuelta del ciclo `while`)*
9. `6 → 7` (`True`: `reservedZone == true`)
10. `6 → 8` (`False`: `reservedZone == false`)
11. `7 → 10`
12. `8 → 9` (`True`: `repeatOffender == true`)
13. `8 → 10` (`False`: `repeatOffender == false`)
14. `9 → 10`

### Cálculo de la complejidad ciclomática

El grafo tiene **N = 10** nodos, **E = 14** aristas, **P = 5** nodos predicado (`1, 3, 4, 6, 8`) y **R = 6** regiones (5 acotadas + 1 exterior):

- Por aristas y nodos: `V(G) = E - N + 2 = 14 - 10 + 2 = 6`
- Por nodos predicado: `V(G) = P + 1 = 5 + 1 = 6`
- Por regiones del grafo plano: `V(G) = R = 6`

### Interpretación del resultado

Una complejidad ciclomática de **6** se ubica en el rango de **1 a 10**, lo que indica un método de **baja complejidad 
y bajo riesgo**, estructurado y mantenible. En términos de pruebas, `V(G) = 6` establece que existen **6 caminos 
linealmente independientes** y que se requieren como mínimo **6 casos de prueba** para recorrer todas las ramas y 
sentencias del método (incluyendo las dos condiciones de salida del bucle `while`: por agotamiento de minutos y por 
alcanzar el tope de `$20.000`).

### Caminos independientes y casos de prueba

| Camino | Secuencia de nodos | Entradas `(excessMinutes, repeatOffender, reservedZone)` | Resultado esperado | Propósito |
|---|---|---|---|---|
| C1 | `1 → 10` | `(0, false, false)` | `$0` | Sin exceso de tiempo (`excessMinutes <= 0`). |
| C2 | `1 → 2 → 3 → 6 → 8 → 10` | `(30, false, false)` | `$5.000` | Multa base sin entrar al `while` y sin recargos. |
| C3 | `1 → 2 → 3 → 6 → 7 → 10` | `(30, false, true)` | `$15.000` | Multa base más recargo de zona reservada (`+$10.000`). |
| C4 | `1 → 2 → 3 → 6 → 8 → 9 → 10` | `(30, true, false)` | `$9.000` | Multa base más recargo de reincidente (`+$4.000`). |
| C5 | `1 → 2 → 3 → 4 → 5 → 3 → 6 → 8 → 10` | `(90, false, false)` | `$8.000` | Ejecuta 1 iteración del `while` y sale por `excessMinutes <= 60`. |
| C6 | `1 → 2 → (3 → 4 → 5)⁵ → 3 → 4 → 6 → 8 → 10` | `(400, false, false)` | `$20.000` | Ejecuta 5 iteraciones y sale por `penalty < 20000` falso (tope `$20.000`). |

## Desafío 3: Convenios con TDD

## Desafío 4: Calidad con SonarQube
