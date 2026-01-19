import java.io.IOException;

public class Main {
	public static void main(String[] args) {
		Control res = new RestaurantSystem();

		UI ui = new UI(res); // UI 클래스의 ui 객체 생성
		try {
			ui.start();
		} catch (IOException e) {
			e.printStackTrace();
		} // ui 객체에 start 함수 실행
	}
}
