package interfaces;

import java.util.List;
import entidades.Sucursal;

public interface SucursalInterface {

    int registrar(Sucursal sucursal);

    List<Sucursal> listar();

    int editar(Sucursal sucursal);

}
