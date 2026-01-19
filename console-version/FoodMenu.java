import java.io.DataOutputStream;
import java.io.DataInputStream;


public class FoodMenu {
	String menuName; // 메뉴 이름 정의
	int price; // 가격 정의
	int quantity; // 수량 정의
	
	public FoodMenu(String menuName, int price, int quantity) { // 객체 생성
		this.menuName = menuName; 
		this.price = price;
		this.quantity = quantity;
	}
	
	public String getMenuName() {
		return menuName; // 메뉴 이름 접근자
	}
	
	public int getPrice() {
		return price; // 가격 접근자
	}
	
	public int getQuantity() {
		return quantity; // 수량 접근자
	}
	
	public void setQuantity(int quantity) {
		this.quantity = quantity; // 수량 설정자
	}
	
	public void decreaseQuantity (int quantity) { // 수량 감소 함수
		this.quantity -= quantity;
	}
	
	public boolean equals(FoodMenu f) { // 메뉴 이름 비교 함수
		if (this.menuName.equals(f.getMenuName())) { // 객체의 메뉴 이름과 전달된 foodMenu 객체의 메뉴 이름 비교
			return true; // 같다면 true 반환
		} else {
			return false; // 다르면 false 반환
		}
	}
	// 메뉴 객체를 파일에 출력
	public void writeMenu(DataOutputStream out) throws Exception{
		out.writeUTF(menuName);	// 메뉴명을 파일에 출력
		out.writeInt(price); //메뉴 비용을 파일에 출력
		out.writeInt(quantity); // 메뉴 수량을 파일에 출력
	}
	
	//파일의 메뉴 데이터를 입력
	public void readMenu(DataInputStream in) throws Exception{
		menuName = in.readUTF();	
		price = in.readInt();	
		quantity = in.readInt();
	}
	
}
