package application;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import model.dao.DaoFactory;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

public class Program {

	public static void main(String[] args) {

		Department obj = new Department(1, "TI");
		System.out.println(obj);

		Seller seller = new Seller(21, "Maria Ribeira", "maria@gmail.com",
				LocalDateTime.parse("22/02/1990 00:00:00", DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")), 2000.00,
				obj);

		SellerDao sellerDao = DaoFactory.createSellerDao();

		System.out.println(seller);
	}

}
