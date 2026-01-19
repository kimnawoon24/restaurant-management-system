package project;
import java.io.*;

public class Menu implements java.io.Serializable{
	String name; // 메뉴 이름
	int cost; // 메뉴 가격
		
	// constructor
	Menu(String name, int cost) {
		this.name = name;
		this.cost = cost;
	}
	
	Menu() {
		
	}

	// name에 대한 getter
	String getName() {
		return this.name;
	}
	
	// price에 대한 getter
	int getPrice(){
		return this.cost;
	}
	
	// 메뉴 저장 함수
	public void writeMenu(ObjectOutputStream out) throws Exception {
		try {
			out.writeUTF(name);
			out.writeInt(cost);
		}
		catch (Exception e) {
			throw new Exception("파일로 출력 불가능");
		}
	}
	
	// 메뉴 복원 함수
	public void readMenu(ObjectInputStream in) throws Exception {
		try {
			this.name = in.readUTF();
			this.cost = in.readInt();
		}
		catch (Exception e) {
			throw new Exception("파일 읽기 불가능");
		}
	}

	// equals 재정의
	public boolean equals(Object obj) {
		if (!(obj instanceof Menu))
			return false;
		Menu menu = (Menu) obj;
		if (name.equals(menu.name))
			return true;
		else
			return false;
	}
}