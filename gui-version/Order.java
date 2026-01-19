package project;

import java.io.*;

public class Order extends Menu implements java.io.Serializable{
	int orderQuantity; // 주문 수량
	
	// constructor
	Order(String name, int cost, int orderQuantity) {
		super(name, cost);
		this.orderQuantity = orderQuantity;
	}
	
	Order() {
		
	}
	
	// pay 함수
	int pay() {
		return this.cost * this.orderQuantity;
	}
	
	// 오더 저장 함수
	public void writeOrder(ObjectOutputStream out) throws Exception {
		try {
			out.writeUTF(name);
			out.writeInt(cost);
			out.writeInt(orderQuantity);
		}
		catch (Exception e) {
			throw new Exception("파일 출력 불가능");
		}
	}
	
	// 오더 복원 함수
	public void readOrder(ObjectInputStream in) throws Exception {
		try {
			this.name = in.readUTF();
			this.cost = in.readInt();
			this.orderQuantity = in.readInt();
		}
		catch (Exception e) {
			throw new Exception("파일 읽기 불가능");
		}
	}

	// equals 재정의
	public boolean equals(Object obj) {
		if (!(obj instanceof Order))
			return false;
		Order order = (Order) obj;
		if (name.equals(order.name))
			return true;
		else
			return false;
	}
}