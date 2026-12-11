# Defectos encontrados

Nombre: Santiago Acosta Calvo

## D1

- Datos: | C2 | VIP | 3 | 70 | TUESDAY | false | Adulto mayor | 45000 | 25.000 - 40% = 15.000; 15.000 x 3 = 45.000 |
- Esperado: 15000
- Obtenido: 10000
- Prueba que lo detecta: manual
- Causa probable: calculo incorrecto

## D2

- Datos: adulto mayor
- Esperado: descuento obtenido
- Obtenido: da error en la prueba
- Prueba que lo detecta: manual 
- Causa probable: debe ser >= para tomar los valores
   if (edad > EDAD_ADULTO_MAYOR) {
            return DESCUENTO_ADULTO_MAYOR;
        }
        return 0;