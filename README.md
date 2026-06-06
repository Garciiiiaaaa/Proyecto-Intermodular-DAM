# ElPajaroVerde — Manual de Explotación

Aplicación web para la gestión de una casa rural, desarrollada con Spring Boot. Permite a los usuarios consultar disponibilidad, realizar reservas y efectuar pagos online mediante Stripe.

---

## Requisitos previos

- Java 17 o superior
- Maven
- MySQL
- Cuenta de [Stripe](https://stripe.com) (para pagos)
- Stripe CLI (para el webhook local)
- Cuenta de Gmail con contraseña de aplicación (para el envío de emails)

---

## Configuración de variables de entorno

Antes de iniciar la aplicación, debes configurar las siguientes variables de entorno en tu sistema o en un archivo `.env` en la raíz del proyecto.

### Stripe

1. Regístrate o inicia sesión en [https://dashboard.stripe.com](https://dashboard.stripe.com)
2. Ve a **Developers → API Keys**
3. Copia tu **Publishable key** y tu **Secret key**

```properties
STRIPE_PUBLIC_KEY=pk_test_...
STRIPE_SECRET_KEY=sk_test_...
```

### Stripe Webhook (Stripe CLI)

El webhook es necesario para que Stripe notifique a la aplicación cuando se completa un pago.

1. Descarga la Stripe CLI desde [https://stripe.com/docs/stripe-cli](https://stripe.com/docs/stripe-cli)
2. Inicia sesión:
```bash
stripe login
```
3. Pon en escucha el webhook apuntando a tu aplicación local:
```bash
stripe listen --forward-to localhost:8080/webhook/stripe
```
4. La CLI te mostrará un `whsec_...` — cópialo y úsalo como:
```properties
STRIPE_WEBHOOK_SECRET=whsec_...
```

>  Este comando debe estar ejecutándose en segundo plano cada vez que uses la aplicación en local.

---

### Correo electrónico (Gmail)

La aplicación envía emails automáticos (confirmaciones de reserva, etc.). Para ello necesitas una **contraseña de aplicación** de Gmail, no tu contraseña normal.

1. Ve a tu cuenta de Google → **Seguridad**
2. Activa la **verificación en dos pasos** (si no la tienes)
3. Ve a **Contraseñas de aplicaciones**
4. Genera una nueva contraseña para "Correo" y copia los 16 caracteres

```properties
GMAIL_USERNAME=tucorreo@gmail.com
GMAIL_APP_PASSWORD=xxxx xxxx xxxx xxxx
```

---

### JWT

No es necesario modificar estos valores para un entorno local, pero en producción **debes cambiar el secreto**:

```properties
app.jwt.secret=tuClaveSuperSecretaMuyLargaYComplejaAquiCambialaEnProduccion
app.jwt.expiration=86400000
app.jwt.header=Authorization
app.jwt.token-prefix=Bearer
```

---

## Configuración de la base de datos

1. Crea la base de datos en MySQL:
```sql
CREATE DATABASE elpajaroverde;
```

2. Configura tus credenciales en `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/elpajaroverde
spring.datasource.username=root
spring.datasource.password=TU_CONTRASEÑA
```

---

## Pasos para iniciar la aplicación

1. Clona el repositorio y accede a la carpeta del proyecto
2. Configura todas las variables de entorno descritas arriba
3. **Inicia la aplicación una primera vez** para que Spring genere las tablas automáticamente:
```bash
mvn spring-boot:run
```
4. Una vez creadas las tablas, **detén la aplicación**
5. Realiza las inserciones manuales descritas a continuación
6. Vuelve a iniciar la aplicación

---

## Inserciones manuales obligatorias

La aplicación requiere que insertes manualmente un **usuario administrador** y una **casa** en la base de datos antes de poder funcionar correctamente.

### Insertar administrador

La contraseña debe estar encriptada con **BCrypt**. Puedes generarla en [https://bcrypt-generator.com](https://bcrypt-generator.com).

```sql
INSERT INTO admins (email, password, nombre, activo)
VALUES (
  'admin@elpajaroverde.com',
  '$2a$12$HASH_BCRYPT_DE_TU_CONTRASEÑA',
  'Administrador',
  true
);
```

---

### Insertar casa

```sql
INSERT INTO casa (nombre, descripcion, capacidad, precio_entre_semana, precio_fin_semana, minimo_noches)
VALUES (
  'El Pájaro Verde',
  'Casa rural con encanto en plena naturaleza.',
  8,
  150.00,
  220.00,
  2
);
```

>  El `id_casa` generado debe coincidir con el valor de `app.casa.id=1` en `application.properties`. Si no es `1`, actualiza esa propiedad con el ID correcto.

---

## Iniciar la aplicación (uso normal)

1. Asegúrate de que MySQL está corriendo
2. Abre una terminal y ejecuta el webhook de Stripe:
```bash
stripe listen --forward-to localhost:8080/webhook/stripe
```
3. En otra terminal, inicia la aplicación:
```bash
mvn spring-boot:run
```
4. Accede en el navegador a: [http://localhost:8080](http://localhost:8080)

---

## Resumen de variables de entorno

| Variable | Descripción |
|---|---|
| `STRIPE_PUBLIC_KEY` | Clave pública de Stripe |
| `STRIPE_SECRET_KEY` | Clave secreta de Stripe |
| `STRIPE_WEBHOOK_SECRET` | Secret del webhook generado por Stripe CLI |
| `GMAIL_USERNAME` | Correo Gmail para envío de emails |
| `GMAIL_APP_PASSWORD` | Contraseña de aplicación de Gmail |
