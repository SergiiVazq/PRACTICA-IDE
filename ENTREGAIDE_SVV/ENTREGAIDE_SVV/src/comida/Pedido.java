package comida;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int id;
    private LocalDate fecha;
    private EstadoPedido estado;
    private Cliente cliente;
    private Repartidor repartidor;
    private List<Producto> productos;

    public Pedido(int id, Cliente cliente) {
        this.id = id;
        this.fecha = LocalDate.now();
        this.estado = EstadoPedido.PENDIENTE;
        this.cliente = cliente;
        this.repartidor = null;
        this.productos = new ArrayList<>();
        cliente.realizarPedido(this);
    }

   
    
    public void agregarProducto(Producto producto) {
        if (this.productos.contains(producto)) {
            System.out.println("Error: El producto '" + producto.getNombre() + "' ya está en el pedido.");
            return;
        }
        this.productos.add(producto);
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

   
    public void asignarRepartidor(Repartidor r) {
        if (this.productos.isEmpty()) {
            System.out.println("Error: No se puede asignar repartidor a un pedido sin productos.");
            return;
        }
        if (r == null || !r.isDisponible()) {
            System.out.println("Error: El repartidor no está disponible.");
            return;
        }
        
        this.repartidor = r;
        this.estado = EstadoPedido.EN_REPARTO;
        r.setDisponible(false); // 
        System.out.println("Pedido " + id + " asignado a " + r.getNombre() + ". Estado: EN REPARTO.");
    }

    
    
    public void entregarPedido() {
        if (this.estado != EstadoPedido.EN_REPARTO) {
            System.out.println("Error: No se puede entregar un pedido que no esté EN REPARTO.");
            return;
        }
        
        
        this.estado = EstadoPedido.ENTREGADO;
        if (this.repartidor != null) {
            this.repartidor.setDisponible(true); 
        }
        System.out.println("Pedido " + id + " ha sido ENTREGADO con éxito.");
    }

    
    public int getId() { return id; }
    public EstadoPedido getEstado() { return estado; }
    public List<Producto> getProductos() { return productos; }
    public Repartidor getRepartidor() { return repartidor; }
}