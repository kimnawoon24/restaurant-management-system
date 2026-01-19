import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

public interface Control {
	void addMenu(String name, int price, int quantity);
	void addTable(String id, int capacity);
	ArrayList<FoodMenu> getMenu();
	ArrayList<Table> getTables();
	//ArrayList<Order> getOrders();
	//int getMenuCount();
	boolean removeTable(String removeTableId);
	boolean removeMenu(String removeMenuName);
	Table getTable(String id);
	FoodMenu getMenuItem(String menuName);
	//int getTableCount();
	//Table[] getTables();
	int searchTableID(Table table);
	int searchMenuName(String menuName);
//	void saveRestaurant(DataOutputStream out) throws FileNotFoundException, IOException, Exception;
	void saveRestaurant(DataOutputStream out) throws FileNotFoundException, IOException, Exception;
	void loadRestaurant(DataInputStream in) throws FileNotFoundException, IOException, Exception;

}
