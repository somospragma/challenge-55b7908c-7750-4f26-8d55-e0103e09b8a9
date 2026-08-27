# Resolución de problemas complejos utilizando estructuras de datos

La empresa necesita un sistema que gestione una lista de productos con sus respectivos precios y categorías. Cada producto debe tener un nombre único y un precio no negativo. El sistema debe ser capaz de manejar la adición, eliminación y actualización de productos de manera eficiente.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Dominio de estructuras de datos para resolución de problemas |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 3-4 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: JDK 17+, Maven 3.9+, IDE con soporte Java.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Ejecuta `mvn compile` en la raíz. Si no hay errores, estás listo.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Modelado de productos

**Objetivo:** Definir la estructura de datos para representar productos y sus atributos.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Cada producto debe tener un nombre único, un precio no negativo y una categoría.
- Define la estructura de datos que mejor se adapte a las necesidades del sistema.

**Entregable:** Estructura de datos definida y documentada.

<details>
<summary>Pistas de conocimiento</summary>

- Considera las ventajas y desventajas de diferentes estructuras de datos para este problema.
- Piensa en cómo manejarías la unicidad de los nombres y la validación de precios.

</details>

### Fase 2: Manejo de operaciones básicas

**Objetivo:** Implementar la adición, eliminación y actualización de productos.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Implementa las operaciones básicas de adición, eliminación y actualización de productos.
- Asegúrate de que el sistema maneje correctamente los nombres duplicados y los precios negativos.

**Entregable:** Operaciones básicas implementadas y documentadas.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo manejarías los edge cases, como nombres duplicados y precios negativos.
- Piensa en la eficiencia de las operaciones que implementes.

</details>

### Fase 3: Optimización y refactoring

**Objetivo:** Optimizar la implementación para mejorar la eficiencia y refactorizar el código para mayor claridad y mantenibilidad.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Analiza la implementación actual y busca oportunidades de optimización.
- Refactoriza el código para mejorar su claridad y mantenibilidad.

**Entregable:** Implementación optimizada y refactorizada.

<details>
<summary>Pistas de conocimiento</summary>

- Considera diferentes algoritmos y estructuras de datos que podrían mejorar la eficiencia.
- Piensa en cómo podrías refactorizar el código para que sea más legible y fácil de mantener.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué estructura de datos elegiste para representar los productos y por qué?
- **paraQueSirve**: ¿Cómo garantizas la unicidad de los nombres y la validación de precios en tu implementación?
- **comoSeUsa**: ¿Cómo implementaste las operaciones básicas de adición, eliminación y actualización de productos?
- **erroresComunes**: ¿Qué edge cases consideras en tu implementación y cómo los manejas?
- **queDecisionesImplica**: ¿Qué decisiones tomaste durante la optimización y refactorización de tu código?

## Criterios de Evaluacion

- Definición de la estructura de datos para representar productos.
- Implementación de las operaciones básicas de adición, eliminación y actualización de productos.
- Manejo de nombres duplicados y precios negativos.
- Optimización y refactorización del código para mejorar la eficiencia y claridad.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
