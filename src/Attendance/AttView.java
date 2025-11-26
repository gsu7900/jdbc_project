package Attendance;

import java.util.List;

public class AttView {

	public static void menu() {
		System.out.println("""
				============선택============
				1. 회원가입
				1-1. 회원탈퇴
				2. login(입실, 퇴실)
				---------------------------
				3. 미입실 조회
				4. 지각 조회
				5. 조퇴 조회
				6. 결석 조회
				7. 미퇴실 조회
				---------------------------
				11. 전체 수강생 조회
				12. 전체 출석기록 조회
				99. stop
				""");
		
	}
	
	public static void printNoCheckInAbs(List<AttDTO> list) {
		System.out.println("=======================결석 목록=======================");
	    for (AttDTO att : list) {
	        System.out.printf("수강생번호: %d\t|이름: %s\t|전화번호: %s\n",
	                att.getEmpno(),
	                att.getEname(),
	                att.getPhone()
	        );
	    }
	}
	
	public static void printIsEarlyLeave(List<AttDTO> list) {
		//select e.empno, ename, phone, checkOut
		System.out.println("=================================조퇴 목록=================================");
	    for (AttDTO att : list) {
	        System.out.printf("수강생번호: %d\t|이름: %s\t|전화번호: %s\t|퇴실시간: %s\n",
	                att.getEmpno(),
	                att.getEname(),
	                att.getPhone(),
	                att.getCheckOut()
	        );
	    }		
	
		
	}
	
	public static void printNoCheckOut(List<AttDTO> list) {
	    System.out.println("=======================미퇴실 목록=======================");
	    for (AttDTO att : list) {
	        System.out.printf("수강생번호: %d\t|이름: %s\t|전화번호: %s\n",
	                att.getEmpno(),
	                att.getEname(),
	                att.getPhone()
	        );
	    }
	}
	
	public static void printIsLate(List<AttDTO> list) {
		//select e.empno, ename, phone, checkIn
		System.out.println("=================================지각 목록=================================");
	    for (AttDTO att : list) {
	        System.out.printf("수강생번호: %d\t|이름: %s\t|전화번호: %s\t|입실시간: %s\n",
	                att.getEmpno(),
	                att.getEname(),
	                att.getPhone(),
	                att.getCheckIn()
	        );
	    }		
	}
	
	public static void printNoCheckIn(List<AttDTO> list) {
	    System.out.println("=======================미입실 목록=======================");
	    for (AttDTO att : list) {
	        System.out.printf("수강생번호: %d\t|이름: %s\t|전화번호: %s\n",
	                att.getEmpno(),
	                att.getEname(),
	                att.getPhone()
	        );
	    }
	}
	
	public static void printEmpList(List<AttDTO> list) {
		System.out.println("==============================================전체 수강생 조회==============================================");
	    for (AttDTO att : list) {
	        System.out.printf("수강생번호: %d\t|이름: %s\t|전화번호: %s\t|과정번호: %s\t|과정명: %s\n",
	                att.getEmpno(),
	                att.getEname(),
	                att.getPhone(),
	                att.getDeptno(),
	                att.getDname()
	        );
	    }		
	}
	public static void printAttendanceList(List<AttDTO> list) {
		System.out.println("=========================================전체 출석기록 조회=========================================");
	    for (AttDTO att : list) {
	        System.out.printf("수강생번호: %d\t|날짜: %s\t|입실: %s\t|지각: %s\t|퇴실: %s\t|조퇴: %s\n",
	                att.getEmpno(),
	                att.getToday().substring(0, 10),
	                att.getCheckIn(),
	                att.getIS_LATE(),
	                att.getCheckOut(),
	                att.getIS_EARLY_LEAVE()
	        );
	    }				
	}
	
//	List<AttDTO> list = attService.selectNoCheckIn(dno); //컨트롤러에서
//	AttView.printNoCheckIn(list);

	
	
	public static void print(String message) {
		System.out.println("[알림]" + message);
	}
	
	public static void print(AttDTO att) {
		System.out.println(att);
	}
	
	public static void print(List<AttDTO> attList) {
		print("=========emp table============");
		for(AttDTO att:attList) {
			print(att);
		}
	}
	public static void insertRequest(String message) {
		System.out.println(message);
	}
	
}
