# Evaluación Final - Programación Orientada a Objetos (ISIL)
## Sistema de Gestión de Productos, Clientes y Ventas (TiendaTech JPA)

Aplicación de consola desarrollada en **Java 21** con **Gradle** y **Jakarta Persistence (JPA / Hibernate)** sobre MySQL. Implementa abstracción, encapsulamiento, herencia, polimorfismo, colecciones (`ArrayList` y `Comparator`), validaciones con `String` y `Math`, y operaciones CRUD transaccionales.
Tiene como propósito administrar una tienda: gestionar productos, clientes y ventas.
Permite principalmente:

1. Registrar, editar, eliminar y consultar productos.
2. Buscar productos por nombre y ordenarlos por precio.
3. Registrar y listar clientes.
4. Crear ventas verificando que el cliente y el producto existan.
5. Descontar automáticamente el stock del producto vendido.
6. Consultar las ventas registradas.

---

## Integrantes y Participación del Equipo

| Integrante | Rol y Archivos Desarrollados | Participación |
| :--- | :--- | :---: |
| **Jesus Alexander Garcia Flores** | Configuración `build.gradle`, menú interactivo e integración en `Main.java` | 20% |
| **Dante Zosimo Alanya Molina** | Superclase `@MappedSuperclass` `Persona.java` y herencia/polimorfismo en `Cliente.java` | 20% |
| **Angie Damaris Evangelista Pardo** | Entidades `@Entity` `Producto.java` y `Venta.java` (control de stock y cálculos con `Math`) | 20% |
| **Misael Yeremi Solis Sánchez** | Unidad de persistencia `persistence.xml`, `JpaUtil.java`   | 20% |
| **Romel Gaspar Cayo** | Lógica de negocio, colecciones, ordenamiento y repositorio en `GestionTiendaService.java`, `README.md` y `TiendaDAO.java` | 20% |

---

## Video de Sustentación en YouTube
🔗 **[Ver video de exposición del equipo](https://youtu.be/R7o7zzFvGu8)**

---

## Tecnologías Utilizadas
- **Lenguaje:** Java 21 (JDK 21)
- **Gestor de Construcción:** Gradle
- **Persistencia:** Jakarta Persistence API (JPA) / Hibernate ORM 6.6
- **Base de Datos:** MySQL 8.0 (`tiendatech_jpa`, creación automática de esquema vía `hibernate.hbm2ddl.auto=update`)
- **IDE:** IntelliJ IDEA

---

## Instrucciones de Ejecución
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/jxux/Final-POO.git

2. Abrir la carpeta Final-POO en IntelliJ IDEA y esperar a que Gradle sincronice el proyecto (requiere JDK 21).
3. Abrir el archivo src/main/java/pe/edu/isil/Main.java.
4. Hacer clic en el botón Run (▶) para iniciar el menú interactivo en consola.
