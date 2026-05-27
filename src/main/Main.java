package main;

import Bank_views.view;
import bankDAO.AccountDAO;
import bank_Controller.AccountController;

public class Main {
	public static void main(String[] args) {
		
		AccountDAO dao = new AccountDAO();
		view view_obj = new view();
		AccountController controller = new AccountController(view_obj, dao);
		controller.run();
		
	}

}
