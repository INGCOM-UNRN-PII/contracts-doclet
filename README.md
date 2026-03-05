# Contract Docs Doclet

Una librería de Javadoc Taglets para documentar contratos de programación (Design by Contract) en proyectos Java.

## Etiquetas de Contrato

Esta librería añade soporte para las siguientes etiquetas personalizadas en Javadoc:

*   `@pre`: Documenta **precondiciones** de métodos y constructores.
*   `@post`: Documenta **postcondiciones** (estados resultantes).
*   `@inv`: Documenta **invariantes** de clase o interfaz.
*   `@throwsContract`: Documenta excepciones lanzadas específicamente por violaciones de contrato.

## Uso en Gradle

Para usar este doclet en tu proyecto, configura la tarea `javadoc` de la siguiente manera:

1.  Añade una configuración de dependencias para el doclet:
    ```gradle
    configurations {
        contractDoclet
    }
    ```

2.  Añade la dependencia (ejemplo si está en GitHub Packages):
    ```gradle
    dependencies {
        contractDoclet 'com.example.contracts:contract-docs:1.0.0'
    }
    ```

3.  Configura la tarea `javadoc`:
    ```gradle
    javadoc {
        options {
            tagletPath configurations.contractDoclet.files.toList()
            addMultilineStringsOption('taglet').setValue([
                'com.example.contracts.doclet.PreConditionTaglet',
                'com.example.contracts.doclet.PostConditionTaglet',
                'com.example.contracts.doclet.InvariantTaglet',
                'com.example.contracts.doclet.ThrowsContractTaglet'
            ])
        }
    }
    ```

## Ejemplo de código

```java
/**
 * @inv {@literal getBalance() >= 0}
 */
public class Account {
    /**
     * @pre {@literal amount > 0}
     * @post {@literal getBalance() == old(getBalance()) + amount}
     */
    public void deposit(double amount) { ... }
}
```

## Publicación

El proyecto incluye una GitHub Action para publicar automáticamente en GitHub Packages cuando se crea un release.
