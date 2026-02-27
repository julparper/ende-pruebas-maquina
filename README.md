# Problema de la máquina de bebidas

Se pide realizar la implementación de una máquina de bebidas (bebidas ilimitadas). Su funcionamiento se describe a continuación:

- El usuario pide la bebida (**solo se permiten estas entradas**):
  - Agua
  - Cerveza

- El usuario introduce su edad (solo están permitidos los números)
  - Si es mayor de edad (Edad >= 18) puede pedir cualquier bebida
  - Si es menor de edad (Edad < 18) solo puede pedir agua o Cerveza

La salida del programa es la bebida seleccionada si es todo correcto o `null` si se ha producido alguna condición de error.

1. Realiza un estudio pruebas de caja Negra
2. Implementar en java, usando maven, una solución que implemente la funcionalidad descrita.
3. Realiza las pruebas del software utilizando Junit.
4. Usando esta solución del ejercicio agrega un breakpoint condicional para que se pare la ejecución cuando `bebida == Bebida.AGUA && edad == 18`. Debuguea el comportamiento del programa.

>Recuerda abrir el proyecto de forma correcta: `pom.xml` tiene que estar en la raíz del proyecto.


> https://github.com/julparper/ende-pruebas-maquina
