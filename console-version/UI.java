import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class UI {
	private Control res; // Control 인터페이스를 구현한 RestaurantSystem 클래스의 멤버 변수 선언
	private Scanner scanner; // Scanner 클래스의 scanner 멤버 변수 선언

	public UI(Control RestaurantSystem) { // UI 클래스 생성자
		this.res = RestaurantSystem;
		this.scanner = new Scanner(System.in);
	}

	public void start() throws IOException {
		while (true) { // false가 될 때까지 실행
			System.out.println();
			System.out.println("1. 관리자");
			System.out.println("2. 손님");
			System.out.print("원하시는 번호를 선택해주세요 : ");

			int number1;
			do {
				try {
					number1 = scanner.nextInt(); // 정수형으로 입력받기
					scanner.nextLine();
					break;
				} catch (InputMismatchException e) { // 정수형이 아니라면 예외 처리
					System.out.print("숫자로 다시 입력해주세요 : ");
					scanner.nextLine(); // 다시 입력 받기
				}
			} while (true);

			switch (number1) { // number1의 숫자에 따라 갈림
			case 1: // number1이 1이면 관리자 모드
				while (true) {
					System.out.println();
					System.out.println("1. 메뉴 추가하기");
					System.out.println("2. 테이블 추가하기");
					System.out.println("3. 메뉴 삭제하기");
					System.out.println("4. 테이블 삭제하기");
					System.out.println("5. 테이블 사용현황 보기");
					System.out.println("6. 돌아가기");
					System.out.print("원하시는 번호를 선택해주세요 : ");

					int number2;
					do {
						try {
							number2 = scanner.nextInt(); // 정수형으로 입력받기
							scanner.nextLine();
							break;
						} catch (InputMismatchException e) { // 정수형이 아니라면 예외 처리
							System.out.print("숫자로 다시 입력해주세요 : ");
							scanner.nextLine();
						}
					} while (true);

					switch (number2) {
					case 1: // 메뉴 추가할 때
						boolean search1 = false; // 기본 search1 false로 설정
						while (!search1) { // false면 계속 실행
							System.out.print("메뉴의 이름을 입력하세요 : ");
							String menuName = scanner.nextLine(); // 메뉴 이름 입력 받기

							if (res.getMenuItem(menuName) == null) { // 메뉴가 존재하지 않으면 실행
								search1 = true; // true로 바꿔 while 문에서 벗어나게 함

								int menuPrice;
								do {
									try {
										System.out.print("메뉴의 가격을 입력하세요 : ");
										menuPrice = scanner.nextInt();
										scanner.nextLine(); // 가격 정수형으로 입력 받기
										break;
									} catch (InputMismatchException e) {
										System.out.println("가격은 정수형이어야 합니다.");
										scanner.nextLine(); // 정수형이 아니라면 예외 처리
									}
								} while (true);

								int menuQuantity;
								do {
									try {
										System.out.print("메뉴의 수량을 입력하세요 : ");
										menuQuantity = scanner.nextInt();
										scanner.nextLine(); // 수량도 정수형을 입력 받기
										break;
									} catch (InputMismatchException e) {
										System.out.println("수량은 정수형이어야 합니다.");
										scanner.nextLine(); // 정수형이 아니라면 예외 처리
									}
								} while (true);

								try {
									res.addMenu(menuName, menuPrice, menuQuantity); // 메뉴 추가하기
								} catch (ArrayIndexOutOfBoundsException e) { // 메뉴 배열의 범위를 벗어나면 예외 생성
									System.out.println("메뉴를 추가할 수 없습니다.");
								}
							} else {
								System.out.println("이미 존재하는 메뉴입니다."); // 메뉴가 찾아진다면 이미 존재하는 메뉴이므로 알려주기
							}
						}
						break;

					case 2:
						boolean search2 = false; // 기본 search2 false로 설정
						while (!search2) {
							System.out.println("테이블 아이디를 입력하세요 : ");
							String id = scanner.nextLine(); // 테이블 id 입력 받기

							Table table = new Table(id, 0); // table 객체 생성
							if (res.searchTableID(table) == -1) { // 아이디가 존재하지 않으면 실행
								search2 = true; // true로 바꿔 while 문에서 벗어나게 함

								int capacity;
								do {
									try {
										System.out.print("수용 인원을 입력하세요 : ");
										capacity = scanner.nextInt();
										scanner.nextLine(); // 수용 인원 정수형으로 입력 받기
										break;
									} catch (InputMismatchException e) {
										System.out.println("수용 인원은 정수형이어야 합니다.");
										scanner.nextLine(); // 정수형이 아니라면 예외 처리
									}
								} while (true);

								try {
									res.addTable(id, capacity); // 테이블 추가하기
								} catch (ArrayIndexOutOfBoundsException e) { // 테이블 배열의 범위를 벗어나면 예외 생성
									System.out.println("테이블을 추가할 수 없습니다.");
								}
							} else {
								System.out.println("이미 존재하는 아이디입니다."); // 아이디가 찾아진다면 이미 존재하는 테이블 아이디이므로 알려주기
							}
						}
						break;

					case 3:
						System.out.print("삭제할 메뉴 이름을 입력하세요 : ");
						String removeMenuName = scanner.nextLine(); // 삭제할 메뉴 이름 입력 받기

						boolean menuRemove = res.removeMenu(removeMenuName); // menuRemove값 removeMenu 함수 통해 받기
						if (menuRemove) {
							System.out.println(removeMenuName + "(이)가 삭제되었습니다."); // true면 메뉴 삭제
						} else {
							System.out.println("메뉴가 존재하지 않습니다."); // false면 존재하지 않는 메뉴라고 알려주기
						}
						break;

					case 4:
						System.out.print("삭제할 테이블 아이디를 입력하세요 : ");
						String removeTableId = scanner.nextLine(); // 삭제할 테이블 아이디 입력 받기

						boolean tableRemove = res.removeTable(removeTableId); // tableRemove값 removeTable 함수 통해 받기
						if (tableRemove) {
							System.out.println(removeTableId + "번 테이블이 삭제되었습니다."); // true면 테이블 삭제
						} else {
							System.out.println("테이블 아이디가 존재하지 않습니다."); // false면 존재하지 않는 테이블이라고 알려주기
						}
						break;

					case 5:
						System.out.println("========= 테이블 현황 =========");
						for (int i = 0; i < res.getTables().size(); i++) {
							Table table = res.getTables().get(i); // table 객체들 받기

							String avail = table.isAvailable() ? "가능" : "불가능"; // 가능인지 불가능인지 isAvailable 함수 통해 받기
							System.out.println("ID: " + table.getId() + " | 사용 가능 여부: " + avail + " | 수용 가능 인원: "
									+ table.getCapacity());
							// 사용 가능 여부와 수용 인원 출력
						}
						System.out.println("==============================");
						break;

					case 6:
						break; // 관리자, 손님 선택 모드로 돌아가기

					default:
						System.out.println("다시 선택해주세요.");
						break;
					}
					if (number2 == 6) {
						break; // 돌아가기 선택하면 while문 벗어나기
					}
				}
				break;

			case 2: // number1이 2면 손님 모드
				while (true) {
					System.out.println();
					System.out.println("1. 메뉴 보기");
					System.out.println("2. 주문하기");
					System.out.println("3. 주문 내역 보기");
					System.out.println("4. 체크아웃 하기");
					System.out.println("5. 돌아가기");
					System.out.println("6. 종료하기");
					System.out.println("7. 저장하기");
					System.out.println("8. 불러오기");
					System.out.print("원하시는 번호를 선택해주세요 : ");

					int number3;
					do {
						try {
							number3 = scanner.nextInt();
							scanner.nextLine();
							break; // 정수형으로 입력 받기
						} catch (InputMismatchException e) {
							System.out.print("숫자로 다시 입력해주세요");
							scanner.nextLine(); // 정수형이 아니면 다시 입력 받기
						}
					} while (true);

					switch (number3) {
					case 1:
						ArrayList<FoodMenu> menus = res.getMenu();
						if ((menus != null && !menus.isEmpty())) { // 메뉴가 비어있지 않다면
							System.out.println("========== 메뉴 ==========");
							for (int i = 0; i < menus.size(); i++) {
								FoodMenu menu = menus.get(i); // ArrayList로 수정
								System.out.println(menu.getMenuName() + " - " + menu.getPrice() + "원 : "
										+ menu.getQuantity() + "개");
							}
							System.out.println("=========================");
						} else {
							System.out.println("메뉴가 없습니다."); // 메뉴가 비어있으면 없다고 출력
						}
						break;

					case 2:
						System.out.print("테이블 ID를 입력하세요 : ");
						String id = scanner.nextLine(); // 테이블 id 입력 받기

						Table table = res.getTable(id); // ArrayList로 수정
						if (table == null) { // 테이블 아이디가 존재하지 않으면
							System.out.println("테이블 아이디가 존재하지 않습니다."); // 존재하지 않는다고 출력
							break;
						}

						System.out.print("원하시는 메뉴를 입력하세요 : ");
						String menuName = scanner.nextLine(); // 메뉴 입력 받기

						FoodMenu menu1 = res.getMenuItem(menuName); // ArrayList로 수정
						if (menu1 == null) { // 같은 메뉴 이름이 찾아지지 않으면
							System.out.println("해당 메뉴가 존재하지 않습니다."); // 해당 메뉴 존재하지 않는다고 출력
							break;
						}
						break;

					case 3:
						System.out.print("테이블 ID를 입력하세요 : ");
						String dispalyTableId = scanner.next(); // 테이블 id 입력 받기

						Table table1 = res.getTable(dispalyTableId); // 해당 id를 가진 table 객체 가져오기
						if (table1 == null) {
							System.out.println("존재하지 않는 테이블 입니다."); // 테이블 id 없으면 존재하지 않는다고 출력
							break;
						}

						System.out.println("========== 주문 내역 ==========");
						System.out.println("테이블 " + table1.getId() + " 주문 내역");
						
						ArrayList<Order> tableOrders1 = table1.getOrders(); // 해당 테이블 id의 주문 목록 가져오기

						if (tableOrders1.isEmpty()) { // 주문 개수가 0이라면
							System.out.println("주문 내역이 없습니다."); // 주문 없다고 출력
						} else {
							ArrayList<Order> orders = table1.getOrders(); // 해당 테이블 id의 orders 배열 정의

							if (orders == null) { // 주문이 없으면 주문 내역 없다고 출력
								System.out.println("주문 내역이 없습니다.");
							} else {
								for (Order order : tableOrders1) {
									String menuItem = order.getMenuName(); // 주문한 메뉴 이름 가져오기
									int quantity1 = order.getOrderQuantity(); // 주문한 메뉴의 수량 가져오기

									System.out.println(menuItem + " - " + quantity1 + "개"); // 메뉴 이름과 주문한 수량 출력하기
								}
							}
						}
						System.out.println("==============================");
						break;

					case 4:
						System.out.print("테이블 ID를 입력하세요 : "); // 테이블 id 입력 받기
						String checkoutTableId = scanner.next();

						Table table2 = res.getTable(checkoutTableId); // 해당 id의 table 객체 가져오기

						if (table2 == null) { // 테이블 아이디가 존재하지 않으면
							System.out.println("존재하지 않는 테이블입니다."); // 존재하지 않는 테이블이라고 출력하기
							break;
						}

						System.out.println("========== 체크아웃 ==========");
						System.out.println("테이블 " + table2.getId() + " 주문 내역");

						ArrayList<Order> tableOrders2 = table2.getOrders(); // 해당 테이블의 주문 목록 가져오기

						if (tableOrders2.isEmpty()) { // 테이블에 주문 내역이 없으면
							System.out.println("주문 내역이 없습니다."); // 주문 내역 없다고 출력
						} else {
							for (Order order : tableOrders2) {
								String menuItem = order.getMenuName(); // 주문한 메뉴 이름 가져오기
								int quantity2 = order.getOrderQuantity(); // 주문한 메뉴의 수량 가져오기

								System.out.println(menuItem + " - " + quantity2 + "개"); // 메뉴 이름과 주문한 수량 출력하기
							}
							System.out.println("총액 : " + table2.totalPay() + "원"); // 총액 출력
						}

						table2.setAvailable(true); // 사용 여부를 가능으로 바꾸기

						System.out.println("==============================");
						break;

					case 5:
						break; // 관리자 손님 선택 모드로 돌아가기

					case 6:
						System.out.println("종료합니다.");
						return;

					case 7:
						try {
							DataOutputStream out = new DataOutputStream(new FileOutputStream("restaurant.dat"));
							res.saveRestaurant(out);
							System.out.println("저장했습니다.");
						} catch (Exception e) {
							e.printStackTrace();
						}
						break;

					case 8:
						try {
							DataInputStream in = new DataInputStream(new FileInputStream("restaurant.dat"));
							res.loadRestaurant(in);
							System.out.println("불러왔습니다.");
						} catch (FileNotFoundException fnfe) {
							System.out.println("파일이 존재하지 않습니다.");
						} catch (IOException ioe) {
							System.out.println("파일을 읽을 수 없습니다.");
						} catch (Exception e) {
							e.printStackTrace();
						}
						break;
					}

					if (number3 == 5) {
						break; // 4번 선택 시 while문 벗어나기
					}
				}
			default:
				System.out.println("다시 선택해주세요.");
				break;
			}
		}
	}
}