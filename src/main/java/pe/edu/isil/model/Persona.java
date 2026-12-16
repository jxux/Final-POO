package pe.edu.isil.model;

import jakarta.persistence.*;

@MappedSuperclass
public abstract class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected int id;

    @Column(nullable = false, unique = true, length = 8)
    protected String dni;

    @Column(nullable = false, length = 100)
    protected String nombre;

    public Persona() {
    }

    public Persona(String dni, String nombre) {
        setDni(dni);
        setNombre(nombre);
    }

    public int getId() {
        return id;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        if (dni == null || !dni.trim().matches("\\d{8}")) {
            throw new IllegalArgumentException("El DNI debe contener exactamente 8 dígitos numéricos.");
        }
        this.dni = dni.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        this.nombre = nombre.trim().toUpperCase();
    }

    public abstract double calcularDescuento(double monto);
}