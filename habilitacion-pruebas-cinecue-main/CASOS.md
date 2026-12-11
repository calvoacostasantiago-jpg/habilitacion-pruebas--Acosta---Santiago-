# Casos de prueba de la calculadora

Nombre:

El esperado sale de las reglas del README, calculado a mano. No lo copie de lo que devuelve el sistema.

| ID | Sala | Cantidad | Edad | Día | Preferencial | Qué prueba | Esperado | Cálculo |
|---|---|---|---|---|---|---|---|---|
| C1 | DOS_D | 2 | 30 | THURSDAY | false | Caso sin descuentos | 24000 | 12.000 x 2 = 24.000 |
| C2 | VIP | 3 | 70 | TUESDAY | false | Adulto mayor | 45000 | 25.000 - 40% = 15.000; 15.000 x 3 = 45.000 |
| C3 | TRES_D | 2 | 11 | FRIDAY | false | Menor de 12 años descuentos | 22.400 | 16.000 - 30% = 11.200; 11.200 x 2 = 22.400|
| C4 | TRES_D | 2 | 60 | FRIDAY | false | 60 años o mas tienes descuentos| 19.200 | 16.000 - 40% = 9.600; 9.600 x 2 = 19.200|
| C5 | DOS_D | 4 | 30 | WEDNESDAY | false |Descuento del miercoles | 38.400 | 12.000 - 20% = 9.600; 9.600 x 4 = 38.400|
| C6 | VIP | 1 | 8 | SATURDAY | true | Descuento Vip menor de 12 años | 21.500 | 25.000 - 30% = 17.500; 17.500 + 4.000 = 21.500 |
| C7 |VIP | 5 | 30 | SATURDAY | false | Borde de R5: menor cantidad con 1 cortesía | 100.000 | 25.000 x 4 = 100.000 |
| C8 | VIP | 10 | 30 | SATURDAY | false | Borde de R5: menor cantidad con 2 cortesías | 200.000 | 25.000 x 8 = 200.000 |
| C9 | VIP | 1 | 11 | WEDNESDAY | true | Miércoles, descuento por edad y silla preferencial | 18.000 | 25.000 - 30% = 17.500; 17.500 - 20% = 14.000; 14.000 + 4.000 = 18.000 |
