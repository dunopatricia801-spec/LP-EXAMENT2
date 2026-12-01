package servlet;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import dao.DAOFactory;
import entidades.Sucursal;
import interfaces.SucursalInterface;

/**
 * Servlet implementation class SucursalServlet
 */
@WebServlet("/SucursalServlet")
public class SucursalServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SucursalServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 DAOFactory dao = DAOFactory.getDaoFactory(DAOFactory.MYSQL);
	        SucursalInterface sucursalInterface = dao.getSucursal();

	        request.setAttribute("sucursales", sucursalInterface.listar());
	        request.getRequestDispatcher("sucursales.jsp").forward(request, response);
	    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		
		 String nombre = request.getParameter("nombre");
	        String region = request.getParameter("region");
	        String provincia = request.getParameter("provincia");
	        String distrito = request.getParameter("distrito");
	        String direccion = request.getParameter("direccion");
	        String gerente = request.getParameter("gerente");
	        String dniGerente = request.getParameter("dniGerente");
	        String estado = request.getParameter("estado");

	        DAOFactory dao = DAOFactory.getDaoFactory(DAOFactory.MYSQL);
	        SucursalInterface sucursalInterface = dao.getSucursal();

	        if (nombre == null || nombre.trim().isEmpty()
	                || region == null || region.trim().isEmpty()
	                || provincia == null || provincia.trim().isEmpty()
	                || distrito == null || distrito.trim().isEmpty()
	                || direccion == null || direccion.trim().isEmpty()
	                || gerente == null || gerente.trim().isEmpty()
	                || dniGerente == null || dniGerente.trim().isEmpty()
	                || estado == null || estado.trim().isEmpty()) {

	            request.setAttribute("mensaje", "Completa todos los campos.");
	            request.setAttribute("sucursales", sucursalInterface.listar());
	            request.getRequestDispatcher("sucursales.jsp").forward(request, response);
	            return;
	        }

	        if (!dniGerente.matches("[0-9]{8}")) {
	            request.setAttribute("mensaje", "El DNI debe tener 8 números.");
	            request.setAttribute("sucursales", sucursalInterface.listar());
	            request.getRequestDispatcher("sucursales.jsp").forward(request, response);
	            return;
	        }

	        Sucursal sucursal = new Sucursal();
	        sucursal.setNombre(nombre);
	        sucursal.setRegion(region);
	        sucursal.setProvincia(provincia);
	        sucursal.setDistrito(distrito);
	        sucursal.setDireccion(direccion);
	        sucursal.setGerente(gerente);
	        sucursal.setDniGerente(dniGerente);
	        sucursal.setEstado(Boolean.parseBoolean(estado));

	        int resultado = sucursalInterface.registrar(sucursal);

	        if (resultado == 1) {
	            request.setAttribute("mensaje", "Sucursal registrada correctamente.");
	        } else {
	            request.setAttribute("mensaje", "No se pudo registrar la sucursal.");
	        }

	        request.setAttribute("sucursales", sucursalInterface.listar());
	        request.getRequestDispatcher("sucursales.jsp").forward(request, response);
	    }
	
}
