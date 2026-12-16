package pe.edu.isil.model;

import jakarta.persistence.*;

@Entity
@Table(name = "clientes")
public class Cliente extends Persona {

    @Column(name = "tipo_cliente", nullable = false, length = 20)
    private String tipoCliente; // REGULAR o VIP

    public Cliente() {
        super();
    }

    public Cliente(String dni, String nombre, String tipoCliente) {
        super(dni, nombre);
        setTipoCliente(tipoCliente);
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        String limpio = (tipoCliente == null) ? "REGULAR" : tipoCliente.trim().toUpperCase();
        if (!limpio.equals("VIP") && !limpio.equals("REGULAR")) {
            throw new IllegalArgumentException("Tipo de cliente inválido. Use REGULAR o VIP.");
        }
        this.tipoCliente = limpio;
    }

    @Override
    public double calcularDescuento(double monto) {
        double porcentaje = "VIP".equals(tipoCliente) ? 0.10 : 0.02;
        return Math.round((monto * porcentaje) * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | DNI: %s | %-22s | Tipo: %s", id, dni, nombre, tipoCliente);
    }
}