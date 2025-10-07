package model;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import girlGame.Player;

/**
 * Servlet implementation class GirlServlet3
 */
@WebServlet("/GirlServlet3")
public class GirlServlet3 extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GirlServlet3() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String story = "A";
		HttpSession session = request.getSession();
		session.setAttribute("story", story);
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/story.jsp");
		dispatcher.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		Player player = (Player)session.getAttribute("player");
		int choice = Integer.parseInt(request.getParameter("choice"));
		System.out.println(choice);
		System.out.println(player.getStep());
		
		
		/*
		String str =request.getParameter("action");
		if(str.equals("選択肢１") && player.getStep() == 0) {
			player.setStep(1);
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/story.jsp");
			dispatcher.forward(request, response);
		}else if(str.equals("選択肢２") && player.getStep() == 0)
		*/
		if(choice == 1 && player.getStep() == 0) {
			player.setStep(1);
			player.setChoice(choice);
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/story.jsp");
			dispatcher.forward(request, response);
		}else if(choice == 2 && player.getStep() == 0) {
			player.setChoice(choice);
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/ending.jsp");
			dispatcher.forward(request, response);
		}else if(choice == 1 && player.getStep() == 1) {
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/ending.jsp");
			dispatcher.forward(request, response);
		}else if(choice == 2 && player.getStep() == 1) {
			player.setStep(2);
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/story.jsp");
			dispatcher.forward(request, response);
		}else if(choice == 1 && player.getStep() == 2) {
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/ending.jsp");
			dispatcher.forward(request, response);
		}else if(choice == 2 && player.getStep() == 2) {
			player.setChoice(choice);
			RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/ending.jsp");
			dispatcher.forward(request, response);
		}
	}

}
