## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).
## Demostraciones guiadas (`stacks.demos`)

Se implementaron las tres demostraciones guiadas adaptadas a la estructura del proyecto y coordinadas desde `StacksDemos` sin métodos `main` en las clases de demostración:

- **`StackDemo1.java`**: Validación de delimitadores (`()`, `[]`, `{}`) mediante `Deque<Character>` (`ArrayDeque`) y verificación de resultados (`check` / `AssertionError`) con control de excepciones para las entradas de prueba.
- **`StackDemo2.java`**: Inversión del orden de palabras manteniendo los caracteres de cada palabra y normalizando espacios mediante `Deque<String>` y `StringBuilder`.
- **`StackDemo3.java`**: Evaluación de expresiones aritméticas posfijas (`+`, `-`, `*`, `/`) con `Deque<Integer>` y manejo de excepciones para expresiones vacías, operandos insuficientes, operandos sobrantes, división por cero y `NumberFormatException`.
- **`StacksDemos.java`**: Clase coordinadora cuyo constructor invoca `run()` en `StackDemo1`, `StackDemo2` y `StackDemo3`, ejecutada desde `App.java`.