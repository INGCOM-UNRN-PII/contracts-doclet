# Contracts Doclet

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

2.  Añade la dependencia:
    ```gradle
    dependencies {
        contractDoclet 'io.github.ingcom-unrn-pii:contracts-doclet:1.0.0'
    }
    ```

3.  Configura la tarea `javadoc`:
    ```gradle
    javadoc {
        options {
            tagletPath configurations.contractDoclet.files.toList()
            addMultilineStringsOption('taglet').setValue([
                'io.github.ingcom_unrn_pii.contracts_doclet.PreConditionTaglet',
                'io.github.ingcom_unrn_pii.contracts_doclet.PostConditionTaglet',
                'io.github.ingcom_unrn_pii.contracts_doclet.InvariantTaglet',
                'io.github.ingcom_unrn_pii.contracts_doclet.ThrowsContractTaglet'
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

El proyecto incluye una GitHub Action para publicar automáticamente en Maven Central y crear releases en GitHub cuando se crea un tag.
