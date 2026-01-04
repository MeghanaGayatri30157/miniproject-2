package com.warehouse.main;

import com.warehouse.util.HibernateUtil;
import com.warehouse.dao.*;
import com.warehouse.entity.*;

import java.time.LocalDate;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

    	try (Scanner sc = new Scanner(System.in)) {
			WarehouseDAO warehouseDAO = new WarehouseDAO();
			SupplierDAO supplierDAO = new SupplierDAO();
			CustomerDAO customerDAO = new CustomerDAO();
			ProductDAO productDAO = new ProductDAO();
			SalesOrderDAO salesOrderDAO = new SalesOrderDAO();

			while (true) {
			    System.out.println("\n1. Add Warehouse");
			    System.out.println("2. Add Supplier");
			    System.out.println("3. Add Customer");
			    System.out.println("4. Add Product");
			    System.out.println("5. Create Sales Order");
			    System.out.println("6. Exit");
			    System.out.print("Choose: ");

			    int choice = sc.nextInt();
			    sc.nextLine();

			    switch (choice) {

			        case 1:
			            Warehouse w = new Warehouse();
			            System.out.print("Warehouse Name: ");
			            w.setName(sc.nextLine());
			            System.out.print("Location: ");
			            w.setLocation(sc.nextLine());
			            warehouseDAO.save(w);
			            System.out.println("Warehouse saved");
			            break;

			        case 2:
			            Supplier s = new Supplier();
			            System.out.print("Supplier Name: ");
			            s.setName(sc.nextLine());
			            System.out.print("Contact: ");
			            s.setContact(sc.nextLine());
			            supplierDAO.save(s);
			            System.out.println("Supplier saved");
			            break;

			        case 3:
			            Customer c = new Customer();
			            System.out.print("Customer Name: ");
			            c.setName(sc.nextLine());
			            System.out.print("Email: ");
			            c.setEmail(sc.nextLine());
			            customerDAO.save(c);
			            System.out.println("Customer saved");
			            break;

			        case 4:
			            Product p = new Product();
			            System.out.print("Product Name: ");
			            p.setName(sc.nextLine());
			            System.out.print("Price: ");
			            p.setUnitPrice(sc.nextDouble());
			            sc.nextLine();
			            p.setStatus("ACTIVE");
			            productDAO.save(p);
			            System.out.println("Product saved");
			            break;

			        case 5:
			            SalesOrder o = new SalesOrder();
			            System.out.print("Customer ID: ");
			            o.setCustomerId(sc.nextInt());
			            System.out.print("Warehouse ID: ");
			            o.setWarehouseId(sc.nextInt());
			            sc.nextLine();

			            o.setOrderDate(LocalDate.now());
			            o.setStatus("CREATED");

			            salesOrderDAO.save(o);
			            System.out.println("Sales Order created");
			            break;

			        case 6:
			            HibernateUtil.shutdown();
			            System.out.println("Application closed");
			            System.exit(0);

			        default:
			            System.out.println("Invalid choice");
			    }
			}
		}
    }
}
