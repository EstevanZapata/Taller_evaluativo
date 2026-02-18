Sección A — Kotlin básico
1. Diferencia entre val y var

   val se utiliza para declarar variables de solo lectura ; una vez asignado su valor, no puede cambiar. var permite la reasignación de valores.
   ``` 
   val idUsuario = 101 // No puede cambiar
   var puntaje = 0     // Puede cambiar
   puntaje = 10        // Correcto 
   ```
2. Interpolación de strings

   Es la capacidad de insertar variables o expresiones directamente dentro de una cadena de texto usando el símbolo $.
```
val nombre = "Luis"
println("Bienvenido, $nombre. Tienes ${5 + 2} mensajes.")
```
3. Concepto de Función

   Es un bloque de código reutilizable que realiza una tarea específica. Ventajas: evita la duplicación de código (DRY), facilita el mantenimiento y mejora la legibilidad al dividir el problema en partes lógicas.


4. Retorno de valor vs. Unit

   Una función que retorna un valor devuelve un dato específico (como Int o String) al finalizar. Una función que retorna Unit no devuelve ningún valor útil (similar a void en otros lenguajes); se usa por sus efectos secundarios, como imprimir en consola.

5. Tipo de dato

   Es una clasificación que indica al compilador qué tipo de información se va a almacenar y qué operaciones se pueden realizar con ella. Ejemplos comunes: Int (enteros), Double (decimales), String (texto) y Boolean (lógico).

6. ¿Por qué usar funciones pequeñas?

   Permite que el código sea más fácil de probar, entender y depurar. Cada función debe tener una "responsabilidad única", lo que reduce la complejidad mental al leer el programa.

Sección B — Condicionales
1. Ejemplo if/else de notas
```
val nota = 85
val resultado = if (nota >= 90) "A"
else if (nota >= 80) "B"
else if (nota >= 70) "C"
else "D"
```
2. ¿Cuándo preferir when?

   Cuando hay más de tres condiciones basadas en una sola variable o cuando se quiere hacer comprobaciones de rango y tipo de forma más limpia y legible que un if/else anidado.

3. Expresiones en Kotlin

   Significa que las estructuras de control pueden devolver un valor que puede ser asignado a una variable.
```
val estado = if (estaLloviendo) "Llevar sombrilla" else "Ir normal"
```

Sección C — Nullabilidad
4. String vs String?

   String no permite valores nulos (es non-nullable). String? es un tipo opcional que puede contener una cadena de texto o el valor null.

1. Safe Call (?.)

   Permite acceder a una propiedad o método de un objeto solo si este no es nulo. Si es nulo, la expresión devuelve null en lugar de lanzar una excepción.
```
val longitud: Int? = nombre?.length
```

2. Operador Elvis (?:)

   Permite definir un valor por defecto en caso de que una expresión sea nula.
```
val nombreReal = nombreUsuario ?: "Invitado"
```

3. Operador de aserción no nula (!!)

   Convierte cualquier valor a un tipo no nulo a la fuerza. Se recomienda evitarlo porque, si el valor resulta ser null, el programa lanzará una NullPointerException. Falla, por ejemplo, al intentar leer el length de una variable que el usuario dejó vacía.

Sección D — POO
4. Clase y Objeto
5. 
   La clase es el plano o molde (ej: Perro). El objeto es la instancia real creada a partir de ese molde (ej: miPerroLucas).

5. Propiedades y Métodos
   Las propiedades son características (datos) y los métodos son acciones (funciones).

Ejemplo Coche: Propiedades (marca, color), Métodos (acelerar(), frenar()).

6. Problema que resuelve la POO

   Organiza el código agrupando datos y comportamientos relacionados. Esto evita tener "variables sueltas" por todo el programa, permitiendo modelar sistemas complejos de forma intuitiva y escalable.

Sección E — Lambdas y Funciones de Orden Superior
7. Lambda

   Es una función anónima (sin nombre) que se puede tratar como un valor.
```
val doble = { numero: Int -> numero * 2 }
```

8. Función de Orden Superior

   Es una función que recibe otra función como parámetro o devuelve una función.
```
fun operar(a: Int, operacion: (Int) -> Int): Int = operacion(a)
````
9. Diferencia entre pasar lambda y llamar función

   Llamar una función ejecuta el código inmediatamente. Pasar una lambda entrega el "bloque de código" a la otra función para que esta decida cuándo y cómo ejecutarlo.

Sección F — Integración
10. Modelo de Usuario

    Crearía una class Usuario con una propiedad cupon: String?. Usaría un if o when dentro de un método de la clase para verificar si el cupón es nulo; si no lo es, aplicaría el descuento correspondiente.

11. Legibilidad y mantenimiento

Usar nombres de variables descriptivos (no x, sino precioTotal).

Mantener las funciones cortas.

Evitar el uso de !! prefiriendo el operador Elvis.

12. Errores comunes

Olvidar que las variables son non-nullable por defecto (se evita usando ?).

Usar var para todo (se evita prefiriendo val siempre que sea posible).

13. Ventaja de la nullabilidad en el tipo

    Elimina los errores de "puntero nulo" en tiempo de ejecución, ya que el compilador te obliga a manejar la posibilidad de un null antes de que la app se rompa frente al usuario.

14. Propuesta de función

```
fun <T> contarSi(lista: List<T>, condicion: (T) -> Boolean): Int { ... }
```
Firma: Recibe una lista de tipo genérico T y una lambda que toma un elemento T y devuelve un Boolean. Devuelve un Int.

15. Reflexión

    El concepto más valioso es la Nullabilidad segura. Cambia la forma de programar de "esperar que no falle" a "garantizar que el código es seguro", lo cual es vital para desarrollar aplicaciones Android estables.