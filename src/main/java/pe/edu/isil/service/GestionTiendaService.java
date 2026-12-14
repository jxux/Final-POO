package pe.edu.isil.service;

import pe.edu.isil.dao.TiendaDAO;
import pe.edu.isil.model.Cliente;
import pe.edu.isil.model.Producto;
import pe.edu.isil.model.Venta;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestionTiendaService {
    private final TiendaDAO dao = new TiendaDAO();  

    public void agregarProducto(String codigo, String nombre, double precio, int stock) {
        String codNormalizado = codigo.trim().toUpperCase();
        if (dao.buscarProductoPorCodigo(codNormalizado) != null) {
            throw new IllegalArgumentException("Ya existe un producto con el código " + codNormalizado);
        }
        Producto nuevo = new Producto(codNormalizado, nombre, precio, stock);
        dao.guardarProducto(nuevo);
    }

    public void editarProducto(String codigo, String nombre, double precio, int stock) {
        String codNormalizado = codigo.trim().toUpperCase();
        Producto existente = dao.buscarProductoPorCodigo(codNormalizado);
        if (existente == null) {
            throw new IllegalArgumentException("No existe un producto con código " + codNormalizado);
        }
        existente.setNombre(nombre);
        existente.setPrecio(precio);
        existente.setStock(stock);
        dao.actualizarProducto(existente);
    }

    public void eliminarProducto(String codigo) {
        String codNormalizado = codigo.trim().toUpperCase();
        if (dao.buscarProductoPorCodigo(codNormalizado) == null) {
            throw new IllegalArgumentException("No se encontró el producto " + codNormalizado);
        }
        dao.eliminarProducto(codNormalizado);
    }

    public List<Producto> listarProductosOrdenadosPorPrecio() {
        List<Producto> lista = new ArrayList<>(dao.listarProductos());
        lista.sort(Comparator.comparingDouble(Producto::getPrecio));
        return lista;
    }

    public List<Producto> buscarProductosPorNombre(String filtro) {
        String texto = (filtro == null) ? "" : filtro.trim().toLowerCase();
        List<Producto> coincidentes = new ArrayList<>();
        for (Producto p : dao.listarProductos()) {
            if (p.getNombre().toLowerCase().contains(texto)) {
                coincidentes.add(p);
            }
        }
        return coincidentes;
    }

    public Cliente registrarCliente(String dni, String nombre, String tipo) {
        Cliente cliente = new Cliente(dni, nombre, tipo);
        dao.guardarCliente(cliente);
        return cliente;
    }

    public List<Cliente> listarClientes() {
        return dao.listarClientes();
    }

    public Venta registrarVenta(int idCliente, String codigoProducto, int cantidad) {
        Cliente cliente = dao.buscarClientePorId(idCliente);
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente no encontrado con ID: " + idCliente);
        }
        Producto producto = dao.buscarProductoPorCodigo(codigoProducto.trim().toUpperCase());
        if (producto == null) {
            throw new IllegalArgumentException("Producto no encontrado: " + codigoProducto);
        }

        producto.descontarStock(cantidad);
        Venta venta = new Venta(cliente, producto, cantidad);
        dao.registrarVentaTransaccional(venta, producto);
        return venta;
    }

    public List<Venta> listarVentas() {
        return dao.listarVentas();
    }
}