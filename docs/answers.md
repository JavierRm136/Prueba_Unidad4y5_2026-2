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

## Desafío 3: Convenios con TDD

## Desafío 4: Calidad con SonarQube
