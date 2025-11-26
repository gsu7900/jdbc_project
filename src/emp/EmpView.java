package emp;

import java.util.List;

//사용자에게 결과를 display목적 , 나중에 JSP->HTML로 대체
public class EmpView {

	public static void insertRequest(String message) {
		System.out.print(message);
	}
	
	public static void menu() {
		System.out.println("----작업선택");
		System.out.println("1.모두조회 2.직원번호로 조회");
		System.out.println("3.부서로조회 4.조건 조회 ");
		System.out.println("5.입력(ALL) 6.입력(필수)");
		System.out.println("7.수정 8.삭제 99.EXIT");
		System.out.println("-----------");
		System.out.print("작업선택>>");
	}
	
	
	public static void print(String message) {
		System.out.println("[알림]" + message);
	}
	
	public static void print(EmpDTO emp) {
		System.out.println(emp);
	}
	public static void print(List<EmpDTO> empList) {
		print("=========여러건의 직원정보============");
		for(EmpDTO emp:empList) {
			print(emp);
		}
	}
}
