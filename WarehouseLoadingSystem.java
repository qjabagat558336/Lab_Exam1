import java.util.ArrayDeque;
import java.util.Scanner;

class warehouse {
	private String id;
	private String item;
	private String qty;

	public warehouse(String id, String item, String qty) {
		this.id = id;
		this.item = item;
		this.qty = qty;
	}

	@Override
	public String toString() {
		return id + " | " + item + " | qty = " + qty;
	}
}

class truck {
	private String name;
	private String driver;

	public truck(String name, String driver) {
		this.name = name;
		this.driver = driver;
	}

	@Override
	public String toString() {
		return name + " | " + driver;
	}
}

public class WarehouseLoadingSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		ArrayDeque<warehouse> warehouseStack = new ArrayDeque<>();
		ArrayDeque<truck> truckQueue = new ArrayDeque<>();

		int choice;

		do {
			System.out.println("\n=== Warehouse Loading System ===");
			System.out.println("[1] Store Item (push)");
			System.out.println("[2] View warehouse stack");
			System.out.println("[3] Register arriving truck (enqueue)");
			System.out.println("[4] View waiting trucks");
			System.out.println("[5] Load next truck (pop item + poll truck)");
			System.out.println("[0] Exit");
			System.out.print("Enter choice: ");
			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				System.out.print("Enter Code: ");
				String id = sc.nextLine();
				System.out.print("Enter Item: ");
				String item = sc.nextLine();
				System.out.print("Enter quantity: ");
				String qty = sc.nextLine();

				warehouse c = new warehouse(id, item, qty);
				warehouseStack.push(c);
				System.out.println("Stored: " + c);
				break;

			case 2:
				System.out.println("\nTOP ->");
				if (warehouseStack.isEmpty()) {
					System.out.println("no stacks.");
				} else {
					for (warehouse con : warehouseStack) {
						System.out.println(con);
					}
				}
				System.out.println("<- BOTTOM");
				break;

			case 3:
				System.out.print("Enter truck plate: ");
				String name = sc.nextLine();
				System.out.print("Enter driver: ");
				String driver = sc.nextLine();

				truck s = new truck(name, driver);
				truckQueue.add(s);
				System.out.print("Registered: " + s);
				break;

			case 4:
				System.out.print("\nFRONT");
				if (truckQueue.isEmpty()) {
					System.out.print("no ships waiting");
				} else {
					for (truck t : truckQueue) {
						System.out.println(t);
					}
				}
				System.out.print("<- REAR");
				break;
			case 5:
				if (warehouseStack.isEmpty() || truckQueue.isEmpty()) {
					System.out.println("Cannot load, Either no trucks or no drivers available :(");
				} else {
					warehouse loadedwarehouse = warehouseStack.pop();
					truck targettruck = truckQueue.poll();
					System.out.println("Loaded: " + loadedwarehouse + " -> " + targettruck);
					System.out.println("Loaded: " + loadedwarehouse + " → " + targettruck);
					System.out.println("Remaining containers: " + warehouseStack.size());
					System.out.println("Remaining ships waiting: " + truckQueue.size());
				}
				break;

			case 0:
				System.out.println("Exiting program...");
				break;

			default:
				System.out.println("Invalid choice. Try again.");
			}
		} while (choice != 0);

		sc.close();

	}
}
