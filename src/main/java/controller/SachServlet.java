package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.LoaisachDAO;
import dao.SachDAO;
import model.Loaisach;
import model.Sach;

/**
 * Servlet implementation class SachServlet
 */
@WebServlet("/sach")
public class SachServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SachServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String action = request.getParameter("action");
	    SachDAO dao = new SachDAO();
	    LoaisachDAO daols = new LoaisachDAO();
	    
	    if (action != null) {
	        switch (action) {
	            case "Save": {
	                String tuade = request.getParameter("tuade");
	                int gia = Integer.parseInt(request.getParameter("gia"));
	                int maloai = Integer.parseInt(request.getParameter("maloai"));
	                
	                Sach sach = new Sach();
	                sach.setTuade(tuade);
	                sach.setGia(gia);
	                
	                LoaisachDAO loaisachDAO = new LoaisachDAO();
	                Loaisach loaisach = loaisachDAO.findByID(maloai);
	                sach.setLs(loaisach);
	                
	                dao.insert(sach);
	                response.sendRedirect("sach");
	                return;
	            }
	            case "del": {
	                int id = Integer.parseInt(request.getParameter("id"));
	                dao.delete(id);
	                response.sendRedirect("sach");
	                return;
	            }
	            case "edit": {
	                int idd = Integer.parseInt(request.getParameter("id"));
	                Sach sachOld = dao.findByID(idd);
	                
	                LoaisachDAO loaisachDAO = new LoaisachDAO();
	                
	                request.setAttribute("sachOld", sachOld);
	                request.setAttribute("loaisachs", loaisachDAO.findAll());
	                request.getRequestDispatcher("edit_sach.jsp").forward(request, response);
	                return;
	            }
	            case "Update": {
	                String tuade = request.getParameter("tuade");
	                int gia = Integer.parseInt(request.getParameter("gia"));
	                int iddd = Integer.parseInt(request.getParameter("id"));
	                int maloai = Integer.parseInt(request.getParameter("maloai"));
	                
	                LoaisachDAO loaisachDAO = new LoaisachDAO();
	                Loaisach loaisach = loaisachDAO.findByID(maloai);
	                
	                Sach sachNew = new Sach(iddd, tuade, gia,loaisach);
	                
	                dao.update(sachNew);
	                
	                response.sendRedirect("sach");
	                return;
	            }
	            default:
	                break;
	        }
	    }

	    List<Sach> lists = dao.findAll();
	    List<Loaisach> listls = daols.findAll();
	    request.setAttribute("loaisachs", listls);
	    request.setAttribute("sachs", lists);
	    request.getRequestDispatcher("sachh.jsp").forward(request, response);
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
