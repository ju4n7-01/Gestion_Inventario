import com.example.proyecto_inventario.dao.ProductoDAO;
import com.example.proyecto_inventario.dao.ProductoDAOimpl;
import com.example.proyecto_inventario.model.Producto;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepository {

    private final ProductoDAO dao = new ProductoDAOimpl();

    public List<Producto> listar() throws SQLException {
        return dao.listar();
    }

    public void guardar(Producto p) throws SQLException {
        validar(p);
        dao.insertar(p);
    }

    public void actualizar(Producto p) throws SQLException {
        validar(p);
        dao.actualizar(p);
    }

    public void eliminar(int id) throws SQLException {
        dao.eliminar(id);
    }

    public ArrayList<Producto> buscarProducto(String nombre) throws SQLException {
        ArrayList<Producto> resultado = new ArrayList<>();
        for (Producto p : dao.listar()) {
            if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public ArrayList<Producto> buscarProducto(String nombre, int idCategoria) throws SQLException {
        ArrayList<Producto> resultado = new ArrayList<>();
        for (Producto p : dao.listar()) {
            if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())
                    && p.getCategoria().getIdCategoria() == idCategoria) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public double calcularValorTotal() throws SQLException {
        double total = 0;
        for (Producto p : dao.listar()) {
            total += p.calcularValorInventario();
        }
        return total;
    }

    private void validar(Producto p) {
        if (p == null) {
            throw new IllegalArgumentException("El producto no puede estar vacío.");
        }
        if (p.getCategoria() == null) {
            throw new IllegalArgumentException("Seleccione una categoría.");
        }
    }
}
