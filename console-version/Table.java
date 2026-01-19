import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;

public class Table {
	private String id; // 테이블 아이디 정의
	private int capacity; // 수용 인원 정의
	private boolean available; // 사용 가능 여부 정의
	private ArrayList<Order> orders; // 주문을 저장하는 ArrayList
	private int totalAmount;

	public Table(String id, int capacity) { // 객체 생성자
		this.id = id;
		this.capacity = capacity;
		this.available = true; // 사용 가능 여부는 true로 기본값 설정
		this.orders = new ArrayList<>(); // ArrayList 초기화
		this.totalAmount = 0;
	}

	public String getId() { // 테이블 아이디 접근자
		return id;
	}

	public int getCapacity() { // 수량 접근자
		return capacity;
	}

	public int getTotalAmount() { // 총액 접근자
		return totalAmount;
	}

	public boolean isAvailable() { // 사용 여부 접근자
		return available;
	}

	public void setAvailable(boolean available) { // 사용 여부 설정자
		this.available = available;
	}

	public ArrayList<Order> getOrders() {
		return orders;
	}

	public void addOrder(Order order) {
		if (order != null) {
			int index = searchOrder(order);
			if (index != -1) {
				Order existOrder = orders.get(index);
				int newQuantity = existOrder.getOrderQuantity() + order.getOrderQuantity();
				existOrder.setOrderQuantity(newQuantity);
			} else {
				orders.add(order);
				available = false;
			}
		} else {
			throw new IllegalArgumentException("주문이 없습니다.");
		}
	}

	public int searchOrder(Order order) {
		for (int i = 0; i < orders.size(); i++) {
			if (orders.get(i).equals(order)) {
				return i;
			}
		}
		return -1;
	}

	public boolean equals(Table t) { // 객체 아이디 동일 여부 판단 //Object O -> Table T
		if (this.id.equals(t.getId()))
			return true; // 같다면 true 반환
		else
			return false; // 다르면 false 반환
	}

	public int totalPay() {
	    int total = 0;
	    for (int i = 0; i < orders.size(); i++) {
	        total += orders.get(i).pay();
	    }
	    return total;
	}

	// 테이블 객체를 파일에 출력
	public void writeTable(DataOutputStream out) throws Exception {
		out.writeUTF(id);
        out.writeInt(capacity);

        out.writeInt(orders.size()); // ArrayList의 크기를 저장

        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            order.writeOrder(out); // 주문 객체들을 파일에 출력
        }
	}

	// 파일의 테이블 데이터를 입력
	public void readTable(DataInputStream in) throws Exception {
		id = in.readUTF();
		capacity = in.readInt();

		int orderCount = in.readInt(); // 주문의 개수를 읽어옴
		orders.clear(); // ArrayList를 비우고 새로운 주문 데이터를 읽어올 준비

		for (int i = 0; i < orderCount; i++) {
			Order order = new Order(id, capacity, orderCount);
			order.readOrder(in);
			orders.add(order); // 주문 객체를 ArrayList에 추가
		}
	}
}
