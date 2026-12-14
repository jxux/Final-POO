package pe.edu.isil.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "ventas")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "producto_codigo")
    private Producto producto;

    @Column(nullable = false)
    private int cantidad;

    @Column(nullable = false)
    private double subtotal;

    @Column(nullable = false)
    private double descuento;

    @Column(nullable = false)
    private double igv;

    @Column(nullable = false)
    private double total;

    @Column(nullable = false)
    private LocalDateTime fecha;

    public Venta() {
    }

    public Venta(Cliente cliente, Producto producto, int cantidad) {
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
        this.fecha = LocalDateTime.now();
        calcularMontos();
    }

    private void calcularMontos() {
        double bruto = producto.getPrecio() * cantidad;
        this.subtotal = Math.round(bruto * 100.0) / 100.0;
        // Polimorfismo: aplica descuento según subclase Cliente
        this.descuento = cliente.calcularDescuento(this.subtotal);
        double baseImponible = this.subtotal - this.descuento;
        this.igv = Math.round((baseImponible * 0.18) * 100.0) / 100.0;
        this.total = Math.round((baseImponible + this.igv) * 100.0) / 100.0;
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public double getSubtotal() { return subtotal; }
    public double getDescuento() { return descuento; }
    public double getIgv() { return igv; }
    public double getTotal() { return total; }
    public LocalDateTime getFecha() { return fecha; }

    @Override
    public String toString() {
        String f = fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        return String.format("Venta #%d [%s] | Cliente: %s (%s) | Prod: %s x%d | Sub: S/%.2f | Desc: S/%.2f | IGV: S/%.2f | Total: S/%.2f",
                id, f, cliente.getNombre(), cliente.getTipoCliente(),
                producto.getNombre(), cantidad, subtotal, descuento, igv, total);
    }
}
