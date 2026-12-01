package dao;

import interfaces.SucursalInterface;

public abstract class DAOFactory {

    public static final int MYSQL = 1;

    public abstract SucursalInterface getSucursal();

    public static DAOFactory getDaoFactory(int tipo) {
        if (tipo == MYSQL) {
            return new MySQLDAOFactory();
        }

        return null;
    }
}