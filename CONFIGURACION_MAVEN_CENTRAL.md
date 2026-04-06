# Configuración para Publicar en Maven Central con JReleaser

Este documento describe los pasos necesarios para configurar la publicación automática del paquete en Maven Central utilizando JReleaser y GitHub Actions.

## Requisitos Previos

### 1. Cuenta en Sonatype Central

1. Crear una cuenta en [Sonatype Central Portal](https://central.sonatype.com/)
2. Verificar el dominio o namespace (por ejemplo, `ar.unrn.contracts`)
3. Generar un token de API:
   - Ir a tu perfil → "Generate User Token"
   - Guardar el username y token generados

### 2. Clave GPG para Firmar Artefactos

Maven Central requiere que todos los artefactos estén firmados con GPG.

#### Generar una clave GPG:

```bash
# Generar nueva clave GPG
gpg --full-generate-key
# Seleccionar: RSA y RSA, 4096 bits, sin expiración
# Usar un email asociado a tu cuenta GitHub

# Listar claves
gpg --list-secret-keys --keyid-format=long

# Exportar clave pública (reemplazar KEY_ID con tu ID de clave)
gpg --armor --export KEY_ID > public.key

# Exportar clave privada
gpg --armor --export-secret-keys KEY_ID > private.key

# Publicar clave pública en servidor de claves
gpg --keyserver keys.openpgp.org --send-keys KEY_ID
gpg --keyserver keyserver.ubuntu.com --send-keys KEY_ID
```

## Configuración de GitHub Secrets

En tu repositorio de GitHub, ve a Settings → Secrets and variables → Actions y agrega los siguientes secrets:

### Secrets Requeridos:

| Secret | Descripción | Ejemplo |
|--------|-------------|---------|
| `MAVEN_CENTRAL_USERNAME` | Username del token de Sonatype Central | `abc123...` |
| `MAVEN_CENTRAL_TOKEN` | Token de Sonatype Central | `xyz789...` |
| `GPG_PASSPHRASE` | Contraseña de tu clave GPG | `tu-contraseña-segura` |
| `GPG_PUBLIC_KEY` | Contenido del archivo `public.key` | `-----BEGIN PGP PUBLIC KEY BLOCK-----...` |
| `GPG_SECRET_KEY` | Contenido del archivo `private.key` | `-----BEGIN PGP PRIVATE KEY BLOCK-----...` |

**Nota:** `GITHUB_TOKEN` ya está disponible automáticamente en GitHub Actions.

## Actualizar Configuración del Proyecto

### 1. Actualizar `build.gradle`

Los placeholders ya están configurados para el repositorio `https://github.com/INGCOM-UNRN-PII/contracts-doclet`.

Si necesitas modificar la información del desarrollador, edita la sección `developers` en `build.gradle`:

```gradle
pom {
    // ...
    developers {
        developer {
            id = 'tu-usuario-github'
            name = 'Tu Nombre Completo'
            email = 'tu.email@ejemplo.com'
        }
    }
}
```

### 2. Actualizar `jreleaser.yml`

La configuración ya está actualizada para el proyecto. Si necesitas modificar los autores, edita:

```yaml
project:
  # ...
  authors:
    - Tu Nombre
```

### 3. Verificar la versión

En `build.gradle`, asegúrate de que la versión esté correctamente configurada:

```gradle
version = '1.0.0'  // o la versión que corresponda
```

## Proceso de Publicación

### Crear un Release

El workflow se activa automáticamente cuando creas un tag que comience con `v`:

```bash
# Crear y pushear un tag
git tag v1.0.0
git push origin v1.0.0
```

O también puedes activar el workflow manualmente desde GitHub Actions → "Publish to Maven Central" → "Run workflow".

### Qué hace el workflow:

1. **Construye** el proyecto con Gradle (incluyendo JAR de fuentes y Javadoc)
2. **Firma** los artefactos con GPG
3. **Publica** los artefactos firmados a staging
4. **Despliega** a Maven Central usando JReleaser
5. **Crea** un GitHub Release con changelog automático basado en commits convencionales

### Verificar la Publicación

1. **Staging en Sonatype**: Los artefactos aparecerán primero en el staging repository
2. **Maven Central**: Después de ~15-30 minutos, estarán disponibles en Maven Central
3. **GitHub Releases**: Se creará automáticamente un release en tu repositorio
4. **Logs**: Los logs de JReleaser están disponibles como artefactos en la ejecución de GitHub Actions

## Troubleshooting

### Error: "gpg: signing failed: Inappropriate ioctl for device"

Asegúrate de que la clave GPG esté correctamente exportada en formato ASCII armored.

### Error: "401 Unauthorized" en Maven Central

Verifica que `MAVEN_CENTRAL_USERNAME` y `MAVEN_CENTRAL_TOKEN` sean correctos.

### Error de verificación de namespace

Asegúrate de haber verificado tu namespace/dominio en Sonatype Central Portal.

### Los artefactos no aparecen en Maven Central

- Verifica el estado en [Sonatype Central Portal](https://central.sonatype.com/publishing)
- Revisa los logs de JReleaser descargables desde GitHub Actions
- El proceso puede tardar hasta 2 horas en propagarse completamente

### Ver los logs de JReleaser

1. Ve a la ejecución del workflow en GitHub Actions
2. Busca el artefacto "jreleaser-logs"
3. Descarga y revisa `trace.log` para detalles del proceso

## Uso del Paquete Publicado

Una vez publicado, los usuarios pueden agregar la dependencia así:

### Gradle:
```gradle
dependencies {
    implementation 'io.github.ingcom-unrn-pii:contracts-doclet:1.0.0'
}
```

### Maven:
```xml
<dependency>
    <groupId>io.github.ingcom-unrn-pii</groupId>
    <artifactId>contracts-doclet</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Configuración de JReleaser

El proyecto utiliza JReleaser mediante un archivo de configuración YAML (`jreleaser.yml`) y la acción de GitHub `jreleaser/release-action`. Esta configuración:

- Genera changelogs automáticos usando commits convencionales
- Crea releases en GitHub con notas de versión
- Despliega a Maven Central
- Firma artefactos automáticamente

## Referencias

- [JReleaser Documentation](https://jreleaser.org/guide/latest/)
- [JReleaser GitHub Action](https://github.com/jreleaser/release-action)
- [Sonatype Central Documentation](https://central.sonatype.org/publish/publish-guide/)
- [GPG Documentation](https://gnupg.org/documentation/)
- [Conventional Commits](https://www.conventionalcommits.org/)
