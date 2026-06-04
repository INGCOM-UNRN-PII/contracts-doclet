# Configuración para Publicar en Maven Central con JReleaser

Este documento describe los pasos necesarios para configurar la publicación automática del paquete en Maven Central utilizando JReleaser y GitHub Actions.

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
3. **Publica** los artefactos firmados a un staging repository local
4. **Despliega** a Maven Central usando JReleaser
5. **Crea** un GitHub Release con changelog automático basado en commits convencionales

**Nota:** El workflow publica directamente a Maven Central. No se publica en GitHub Packages para evitar problemas de autenticación y porque Maven Central es el repositorio estándar para bibliotecas Java públicas.

### Verificar la Publicación

1. **Staging en Sonatype**: Los artefactos aparecerán primero en el staging repository
2. **Maven Central**: Después de ~15-30 minutos, estarán disponibles en Maven Central
3. **GitHub Releases**: Se creará automáticamente un release en tu repositorio
4. **Logs**: Los logs de JReleaser están disponibles como artefactos en la ejecución de GitHub Actions

## Troubleshooting

### Error: "gpg: signing failed: Inappropriate ioctl for device"

Asegúrate de que la clave GPG esté correctamente exportada en formato ASCII armored.

### Error: "401 Unauthorized" en Maven Central

**Causas posibles:**
1. El `MAVEN_CENTRAL_USERNAME` o `MAVEN_CENTRAL_TOKEN` son incorrectos
2. El token ha expirado o fue revocado
3. Los secrets en GitHub tienen espacios en blanco adicionales

**Solución:**
- Ve a [Sonatype Central Portal](https://central.sonatype.com/) → Account
- Genera un nuevo token ("Generate User Token")
- Copia cuidadosamente el username y password (sin espacios extras)
- Actualiza los secrets en GitHub Settings → Secrets and variables → Actions
- Si ya existen, edítalos con "Update" (no crees duplicados)

### Error: "No se puede encontrar el namespace" o "Namespace not verified"

**Causa:**
El namespace `io.github.ingcom-unrn-pii` no ha sido verificado en Sonatype Central.

**Solución:**
1. Ve a [Sonatype Central Portal](https://central.sonatype.com/)
2. Navega a "Namespaces" en el menú
3. Busca tu namespace o agrégalo si no existe
4. Sigue el proceso de verificación (crear un repositorio temporal o agregar token en biografía)
5. Espera a que la verificación se complete (es automática, tarda ~1 minuto)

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

## Preguntas Frecuentes (FAQ)

### ¿Cuál es la diferencia entre Sonatype Central y Sonatype OSSRH?

**Sonatype Central** (central.sonatype.com) es la plataforma nueva y moderna para publicar en Maven Central. Es más simple, automatizada y no requiere abrir tickets JIRA. **Este proyecto usa Sonatype Central**.

**Sonatype OSSRH** (oss.sonatype.org) es el sistema antiguo que requería crear tickets en JIRA y esperar aprobación manual. Ya no se recomienda para proyectos nuevos.

### ¿Necesito pagar para publicar en Maven Central?

No, Maven Central es completamente gratuito para proyectos de código abierto.

### ¿Cuánto tarda en aparecer mi paquete en Maven Central después de publicar?

- **Staging:** Inmediato (segundos)
- **Maven Central búsqueda:** 15-30 minutos
- **Propagación completa:** Hasta 2 horas
- **Índices de búsqueda:** Puede tardar hasta 4 horas

### ¿Puedo reutilizar las mismas credenciales en varios proyectos?

Sí, el mismo `MAVEN_CENTRAL_USERNAME` y `MAVEN_CENTRAL_TOKEN` se pueden usar en todos tus proyectos bajo el mismo namespace verificado.

### ¿Qué pasa si pierdo mi MAVEN_CENTRAL_TOKEN?

No hay forma de recuperarlo. Debes generar un nuevo token en Sonatype Central Portal → Account → Generate User Token. Luego actualiza el secret en GitHub.

### ¿Es seguro guardar las claves GPG en GitHub Secrets?

Sí, GitHub Secrets están encriptados y solo son accesibles por los workflows de GitHub Actions. Nunca se exponen en logs ni son accesibles públicamente.

### ¿Puedo publicar manualmente sin GitHub Actions?

Sí, puedes ejecutar localmente:
```bash
./gradlew publish
# Luego usar JReleaser CLI para el release
```

Sin embargo, necesitarás configurar las variables de entorno manualmente.

### ¿Por qué no se publica en GitHub Packages?

Este proyecto está configurado para publicar solo en Maven Central por las siguientes razones:

1. **Maven Central es el estándar** para bibliotecas Java públicas
2. **GitHub Packages requiere autenticación** incluso para descargar paquetes públicos
3. **Maven Central es más accesible** - cualquiera puede usar la dependencia sin configuración adicional
4. **Evita duplicación** - no necesitas mantener el paquete en dos repositorios

Si deseas publicar también en GitHub Packages, puedes agregar el paso al workflow, pero los usuarios necesitarán configurar credenciales para descargar el paquete.

## Referencias

- [JReleaser Documentation](https://jreleaser.org/guide/latest/)
- [JReleaser GitHub Action](https://github.com/jreleaser/release-action)
- [Sonatype Central Documentation](https://central.sonatype.org/publish/publish-guide/)
- [Sonatype Central Portal](https://central.sonatype.com/)
- [GPG Documentation](https://gnupg.org/documentation/)
- [Conventional Commits](https://www.conventionalcommits.org/)
