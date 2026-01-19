import java.io.DataInputStream;
import java.io.DataOutputStream;

public class Order extends FoodMenu { // FoodMenu를 상속
	private int orderQuantity; // 주문 수량 정의
	
	public Order(String menuName, int price, int orderQuantity) { // 객체 생성자
		super(menuName, price, 0); // FoodMenu의 메뉴 이름, 가격 가져오기
		this.orderQuantity = orderQuantity;
	}
	
	public int getOrderQuantity() {
		return orderQuantity; // 수량 접근자
	}
	
	public void setOrderQuantity(int orderQuantity) {
		this.orderQuantity = orderQuantity; // 수량 설정자
	}
	
	public int pay() {
		return orderQuantity * getPrice(); // 주문 수량 * 가격
	}
	
	// 메뉴 객체를 파일에 출력
	public void writeOrder(DataOutputStream out) throws Exception{
		out.writeUTF(menuName);	// 메뉴명을 파일에 출력
		out.writeInt(price);	// 메뉴 비용을 파일에 출력
		out.writeInt(orderQuantity);//주문 수량을 파일에 출력
	}
	
	//파일의 주문 데이터를 입력
	public void readOrder(DataInputStream in) throws Exception{
		menuName = in.readUTF();	
		price = in.readInt();	
		orderQuantity = in.readInt();
	}
}
