package com.example.miformacionctma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.miformacionctma.ui.theme.MiFormacionCTMATheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MiFormacionCTMATheme {
                PantallaInicio(nombre = "Andres Betancur")
            }
        }
    }
}

@Composable
fun PantallaInicio(nombre: String = "Andres Betancur") {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Encabezado dentro de una Card
        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Mi Formación CTMA",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Hola, $nombre",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Contenido principal en otra Card
        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Aquí organizarás actividades y evidencias.",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Medium
                    )
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = """
            Que es el Manifiesto Ágil: 
            
El Manifiesto Ágil es un conjunto de ideas y buenas prácticas que ayudan a desarrollar proyectos, especialmente de software, de una forma más organizada, flexible y colaborativa. Su objetivo es entregar un buen producto, adaptándose a los cambios y trabajando en equipo.

Los 4 valores del Manifiesto Ágil

1. Individuos e interacciones sobre procesos y herramientas
Lo que entiendo:
Para mí, esto significa que es más importante que las personas se comuniquen bien y trabajen juntas que depender solo de reglas o programas. Si el equipo se entiende, el trabajo sale mucho mejor.

2. Software funcionando sobre documentación extensa
Lo que entiendo:
Yo entiendo que es mejor tener un programa que ya funcione, aunque no tenga tantos documentos, que tener muchos papeles escritos pero un programa que todavía no sirve.

3. Colaboración con el cliente sobre negociación contractual
Lo que entiendo:
Creo que lo importante es escuchar al cliente y trabajar con él durante todo el proyecto, para que el resultado sea realmente lo que necesita y no solo cumplir lo que decía un contrato al principio.

4. Respuesta ante el cambio sobre seguir un plan
Lo que entiendo:
Entiendo que los cambios pueden aparecer en cualquier momento y no hay que verlos como un problema. Lo mejor es adaptarse y buscar la manera de mejorar el proyecto.

        Los 12 principios del Manifiesto Ágil

1. Satisfacer al cliente con entregas continuas
Lo que entiendo:
Pienso que el cliente debe ir viendo avances poco a poco, para saber que el proyecto va por buen camino y hacer cambios si hace falta.

2. Aceptar los cambios
Lo que entiendo:
Entiendo que cambiar de idea o agregar nuevas cosas es normal. Lo importante es adaptarse y no quedarse haciendo siempre lo mismo.

3. Entregar resultados con frecuencia
Lo que entiendo:
Para mí, es mejor mostrar avances constantemente que esperar hasta el final para entregar todo de una sola vez.

4. Trabajar junto con el cliente
Lo que entiendo:
Creo que cuando el cliente participa y da su opinión durante el proyecto, es más fácil obtener un mejor resultado.

5. Confiar en las personas del equipo
Lo que entiendo:
Yo entiendo que si las personas están motivadas y se les da confianza, trabajan con más ganas y hacen mejor su trabajo.

6. Comunicarse de forma directa
Lo que entiendo:
Pienso que hablar directamente con los compañeros evita malos entendidos y ayuda a resolver los problemas más rápido.

7. Medir el progreso con resultados
Lo que entiendo:
Para mí, el verdadero avance se nota cuando el proyecto funciona, no solo porque haya muchas tareas terminadas en una lista.

8. Mantener un ritmo de trabajo constante
Lo que entiendo:
Creo que es mejor trabajar de forma organizada y sin exceso de presión, para mantener un buen rendimiento durante todo el proyecto.

9. Buscar siempre hacer un buen trabajo
Lo que entiendo:
Entiendo que es importante hacer las cosas con calidad desde el principio, porque así se evitan muchos problemas después.

10. Hacer las cosas de forma simple
Lo que entiendo:
Para mí, no tiene sentido complicar un proyecto si existe una forma más sencilla de resolver el mismo problema.

11. Trabajar como un equipo organizado
Lo que entiendo:
Creo que cuando cada persona sabe qué hacer y el equipo toma decisiones en conjunto, el trabajo sale mejor y más rápido.

12. Mejorar constantemente
Lo que entiendo:
Entiendo que siempre es bueno revisar lo que se hizo, aprender de los errores y buscar nuevas formas de hacer mejor el trabajo la próxima vez.

            📌 ¿Qué es Scrum?
Scrum es un marco de trabajo ágil que se utiliza para gestionar proyectos complejos. Se basa en ciclos cortos llamados Sprints, donde el equipo desarrolla incrementos del producto, recibe retroalimentación y se adapta a los cambios. Su objetivo es entregar valor de manera continua y fomentar la colaboración.

👥 Roles en Scrum
Product Owner: Representa al cliente, define qué se debe construir y prioriza el trabajo en el Product Backlog.

Scrum Master: Facilita el proceso Scrum, ayuda al equipo a seguir las reglas del marco y elimina obstáculos.

Development Team: Grupo de profesionales que construyen el producto. Son autoorganizados y responsables de cumplir los objetivos del Sprint.

📦 Artefactos de Scrum
Product Backlog: Lista priorizada de todo lo que se necesita para el producto.

Sprint Backlog: Conjunto de tareas seleccionadas del Product Backlog para realizar durante un Sprint.

Incremento: Resultado del Sprint, una versión funcional del producto que aporta valor y está lista para entregar.

🔁 Ceremonias de Scrum
Sprint Planning: Reunión para planificar qué se hará en el Sprint y cómo se logrará.

Daily Scrum: Reunión diaria de 15 minutos para sincronizar el trabajo y detectar bloqueos.

Sprint Review: Al final del Sprint, el equipo muestra lo que logró y recibe retroalimentación.

Sprint Retrospective: Reunión para reflexionar sobre el proceso y proponer mejoras para el siguiente Sprint.

En resumen: Scrum combina roles claros, artefactos definidos y ceremonias estructuradas para que los equipos trabajen de forma colaborativa, adaptativa y con entregas de valor constantes.

            📌 ¿Qué son las pruebas?
Las pruebas de software son actividades que buscan detectar errores, validar funcionalidades y asegurar la calidad de un producto antes de que llegue al usuario final.
Se pueden realizar de forma manual (ejecutadas por personas) o automatizada (ejecutadas por scripts y herramientas).

🔎 Tipos principales de pruebas
✅ Pruebas funcionales
Pruebas unitarias: verifican funciones o métodos individuales.

Pruebas de integración: comprueban que los módulos trabajen bien juntos.

Pruebas de sistema: validan el sistema completo.

Pruebas de aceptación: confirman que el producto cumple con las necesidades del cliente.

⚙️ Pruebas no funcionales
Pruebas de rendimiento: miden velocidad, estabilidad y capacidad bajo carga.

Pruebas de carga: evalúan el comportamiento con muchos usuarios simultáneos.

Pruebas de estrés: llevan el sistema al límite para ver cómo responde.

Pruebas de seguridad: buscan vulnerabilidades y riesgos de ataques.

Pruebas de usabilidad/accesibilidad: verifican que el software sea fácil de usar y accesible para personas con discapacidades.

🧩 Pruebas estructurales
Pruebas de caja blanca: se basan en el conocimiento del código interno.

Pruebas de caja negra: se enfocan en la funcionalidad sin mirar el código.

Pruebas de mutación: modifican el código para comprobar la efectividad de los casos de prueba.

🔄 Pruebas relacionadas con cambios
Pruebas de regresión: aseguran que nuevas funciones no dañen las existentes.

Pruebas de humo (smoke tests): verifican rápidamente que el sistema arranque sin fallos graves.

Pruebas exploratorias: realizadas manualmente para descubrir errores inesperados.


                    """.trimIndent(),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 16.sp,
                        lineHeight = 22.sp
                    )
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaInicioPreview() {
    MiFormacionCTMATheme {
        PantallaInicio("Aprendiz")
    }
}
