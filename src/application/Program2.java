package application;

import java.util.List;
import java.util.Scanner;

import db.DB;
import model.dao.DaoFactory;
import model.dao.DepartmentDao;
import model.entities.Department;

public class Program2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		DepartmentDao depDao = DaoFactory.createDepartmentDao();

		System.out.println("=== TESTE 1: department findById ===");
		Department dep = depDao.findById(3);

		System.out.println(dep);

		System.out.println("\n=== TESTE 3: department findAll ===");
		List<Department >list = depDao.findAll();

		list.forEach(System.out::println);

		System.out.println("\n=== TESTE 4: department insert ===");
		Department newDep = new Department(null, "Plumbing");
		depDao.insert(newDep);
		System.out.println("Inserted! New Id = " + newDep.getId());

		System.out.println("\n=== TESTE 5: department update ===");
		dep = depDao.findById(1);
		dep.setName("IT");
		depDao.update(dep);
		System.out.println("Updated! New Info = " + dep);

		System.out.println("\n=== TESTE 6: department deleteById ===");
		System.out.println("Enter Id to delete: ");
		int id = sc.nextInt();
		depDao.deleteById(id);
		System.out.println("Deleted department!");

		sc.close();
		DB.closeConnection();

	}

}
