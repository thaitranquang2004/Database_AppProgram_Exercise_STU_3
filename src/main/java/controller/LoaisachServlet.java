package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import dao.LoaisachDAO;
import model.Loaisach;

/**
 * Servlet implementation class LoaisachServlet
 */
@WebServlet("/loaisach")
public class LoaisachServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoaisachServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String action = request.getParameter("action");
	    LoaisachDAO dao = new LoaisachDAO();
	    
	    if (action != null) {
	        switch (action) {
	            case "Save": {
	                String tenloai = request.getParameter("tenloai");
	                Loaisach ls = new Loaisach();
	                ls.setTenloai(tenloai);
	                dao.insert(ls);
	                response.sendRedirect("loaisach");
	                return;
	            }
	            case "del": {
	                int id = Integer.parseInt(request.getParameter("id"));
	                dao.delete(id);
	                response.sendRedirect("loaisach");
	                return;
	            }
	            case "edit": {
	                int idd = Integer.parseInt(request.getParameter("id"));
	                Loaisach lsold = dao.findByID(idd);
	                request.setAttribute("lsold", lsold);
	                request.setAttribute("loaisachs", dao.findAll());
	                request.getRequestDispatcher("edit.jsp").forward(request, response);
	                return;
	            }
	            case "Update": {
	                String tloai = request.getParameter("tenloai");
	                int iddd = Integer.parseInt(request.getParameter("id"));
	                
	                Loaisach lsnew = new Loaisach(iddd, tloai);
	                
	                dao.update(lsnew);
	                
	                response.sendRedirect("loaisach");
	                return;
	            }
	            default:
	                break;
	        }
	    }

	    List<Loaisach> listls = dao.findAll();
	    request.setAttribute("loaisachs", listls);
	    request.getRequestDispatcher("index.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
