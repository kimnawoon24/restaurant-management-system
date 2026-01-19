import java.io.DataInputStream;
import java.util.ArrayList;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.FileNotFoundException;

public class RestaurantSystem implements Control { // Control 인터페이스의 함수를 RestaurantSystem에서 구현
	private ArrayList<FoodMenu> menu; // ArrayList로 메뉴를 저장
	private ArrayList<Table> tables;

	public RestaurantSystem() {
		menu = new ArrayList<>();// ArrayList로 메뉴 초기화
		tables = new ArrayList<>(); // ArrayList로 테이블 초기화
	}
	
	public ArrayList<FoodMenu> getMenu() {
		return menu; // 메뉴 접근자
	}

	public ArrayList<Table> getTables() {
		return tables; // 테이블 접근자
	}

	public Table getTable(String id) { // 테이블 접근자
		for (int i = 0; i < tables.size(); i++) {
			Table table = tables.get(i);
	        if (table.getId().equals(id)) { // getId() 메서드를 사용하여 입력 받은 id와 비교
	            return table; // 일치하면 테이블 반환
	        }
	    }
		return null; // 일치 안 하면 null 반환
	}

	public FoodMenu getMenuItem(String menuName) { // 메뉴 이름 접근자
		for (int i = 0; i < menu.size(); i++) {
			FoodMenu item = menu.get(i); // 배열의 모든 메뉴 확인
			if (item.getMenuName().equals(menuName)) { // getMenuName() 함수를 사용하여 입력 받은 menuName과 비교
				return item; // 일치하면 메뉴 반환
			}
		}
		return null; // 일치 안 하면 null 반환
	}

	public void addTable(String id, int capacity) { // 테이블 추가 함수
		Table newTable = new Table(id, capacity); // 새로운 테이블 객체 생성
	    tables.add(newTable); // ArrayList에 새 테이블 추가
	}

	public void addMenu(String name, int price, int quantity) {
		FoodMenu newMenu = new FoodMenu(name, price, quantity); // 해당 이름, 가격, 수량을 가진 새로운 FoodMenu 객체 만들기
		int index = searchMenuName(name); // 존재하는 메뉴인지 아닌지 searchMenuName 함수 통해 검색

		if (index != -1) {
			menu.get(index).setQuantity(menu.get(index).getQuantity() + quantity); // 이미 존재하는 메뉴라면 수량만 증가시키고 종료
		} else {
			menu.add(newMenu); // ArrayList에 새 메뉴 추가
		}
	}

	public boolean removeTable(String id) { // 테이블 삭제 함수
		 for (int i = 0; i < tables.size(); i++) {
		        if (tables.get(i).getId().equals(id)) { // getId() 메서드를 사용하여 입력 받은 id와 비교
		            tables.remove(i); // ArrayList에서 테이블 제거
		            return true;
		        }
		    }
		    return false;
	}

	public boolean removeMenu(String menuName) { // 메뉴 삭제 함수
		int index = searchMenuName(menuName);
		if (index != -1) {
			// ArrayList에서 메뉴 삭제
			menu.remove(index);
			return true;
		} else {
			return false;
		}
	}

	public int searchTableID(Table table) { // 테이블 id search 함수
		for (int i = 0; i < tables.size(); i++) {
			if (tables.get(i).equals(table)) { // 테이블 id가 같은 게 있으면
				return i; // 배열 인덱스 값 반환
			}
		}
		return -1; // 없으면 -1 반환
	}

	public int searchMenuName(String menuName) { // 메뉴 이름 search 함수
		for (int i = 0; i < menu.size(); i++) {
			if (menu.get(i).getMenuName().equals(menuName)) {
				return i;
			}
		}
		return -1; // 없으면 -1 반환
	}

	// 레스토랑 정보 저장
	public void saveRestaurant(DataOutputStream out) throws FileNotFoundException, IOException, Exception {
		out.writeInt(menu.size()); // 메뉴 수(ArrayList 크기 사용)
		// 반복을 통해 menu[]에 저장된 메뉴 객체들의 요소를 프리미티브 타입으로 파일에 출력
		for (int i = 0; i < menu.size(); i++) {
			menu.get(i).writeMenu(out);
		}

		out.writeInt(tables.size()); // 테이블 수
		// 반복을 통해 tables[]에 저장된 테이블 객체들의 요소를 프리미티브 타입으로 파일에 출력
		for (int i = 0; i < tables.size(); i++) {
			tables.get(i).writeTable(out);
		}

		out.close(); // 스트림 닫기
	}

	// 레스토랑 정보 불러오기
	public void loadRestaurant(DataInputStream in) throws FileNotFoundException, IOException, Exception {
		int menuCount = in.readInt();// 메뉴 수
		int tableCount = in.readInt();
		// menu1 객체 생성 후 메뉴 데이터를 읽어 menu[]에 저장

		// ArrayList를 초기화
		menu = new ArrayList<>();
		tables = new ArrayList<>();

		for (int i = 0; i < menuCount; i++) {
			FoodMenu menu1 = new FoodMenu(null, i, i);
			menu1.readMenu(in);
			menu.add(menu1);
		}

		tableCount = in.readInt();// 테이블 수
		// table 객체 생성 후 테이블 데이터를 읽어 tables[]에 저장
		for (int i = 0; i < tableCount; i++) {
			Table table = new Table(null, i);
			table.readTable(in);
			tables.add(table);
		}
	}
}
