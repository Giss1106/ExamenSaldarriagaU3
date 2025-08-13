package com.videojuegos.controlador;

import com.videojuegos.dao.ProductoDAOImpl;
import com.videojuegos.modelo.Producto;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import jakarta.faces.view.ViewScoped;
import java.io.Serializable;
import java.util.List;


@Named
@ViewScoped
public class ProductoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Producto producto = new Producto();
    private ProductoDAOImpl dao = new ProductoDAOImpl();

    public void registrar() {
        dao.insertar(producto);
        producto = new Producto();
    }

    public void eliminar(int id) {
        dao.eliminar(id);
    }

    public List<Producto> getProductos() {
        return dao.listarTodos();
    }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
}
