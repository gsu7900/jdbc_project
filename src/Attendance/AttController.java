package Attendance;

//import java.sql.Date;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class AttController {
	static Scanner sc = new Scanner(System.in);
	AttService attService = new AttService();
	AttDTO user;
	
	public static void main(String[] args) {
		AttController attController = new AttController();
		boolean isStop = false;
		while(!isStop) {
			AttView.menu();
			String job = sc.next();
			switch(job) {
			case "1" ->{attController.f_insert();}
			case "1-1"->{attController.f_delete();}
			case "2" ->{attController.f_login();}
			
			case "3" ->{attController.f_selectNoCheckIn();}//미입실 조회
			case "4" ->{attController.f_selectIsLate();}//지각 조회
			case "5" ->{attController.f_selectIsEarlyLeave();}//조퇴 조회
			case "6" ->{attController.f_selectNoCheckInAbs();}//결석 조회
			case "7" ->{attController.f_selectNoCheckOut();}//미퇴실 조회

			case "11" ->{attController.f_selectAll();}	//전체 수강생 (emp 테이블) 조회
			case "12" ->{attController.f_selectAllatt();}//전체 출석기록 조회
			case "99" ->{isStop = true;}
			
			default -> System.out.println("다시 입력하세요");

			}
		}
	}
	
	private void f_delete() {
		AttDTO att = keyboard_insertForDelete();
		String message = attService.deleteService(att);
		AttView.print(message);
		
	}

	private AttDTO keyboard_insertForDelete() {

		AttDTO att = new AttDTO();
		
		
		int empno = 0;
	    while (true) {
	        AttView.insertRequest("empno>> ");
	        try {
	            empno = sc.nextInt();
	            break;  // 정상 입력이면 반복 종료
	        } catch (InputMismatchException e) {
	            //System.out.println("숫자만 입력하세요!");
	            sc.nextLine(); // 잘못된 입력 버퍼 비우기
	        }
	    }
		
		AttView.insertRequest("password>>");
		String password = sc.next();
		
		att.setEmpno(empno);
		att.setPassword(password);
		return att;
	
	}

	private void f_selectNoCheckOut() {
		int dno = 0;
		boolean valid = false;

		while (!valid) {
		    System.out.print("과정번호를 입력하세요 >> ");
		    try {
		        dno = AttController.sc.nextInt();
		        valid = true; // 정상 입력이면 종료
		    } catch (InputMismatchException e) {
		        //System.out.println("숫자만 입력하세요!");
		        AttController.sc.nextLine(); // 잘못 입력된 토큰 버리기
		    }
		}
		List<AttDTO> list = attService.selectNoCheckOut(dno);
		AttView.printNoCheckOut(list);
	}

	private void f_selectIsEarlyLeave() {
		int dno = 0;
		boolean valid = false;

		while (!valid) {
		    System.out.print("과정번호를 입력하세요 >> ");
		    try {
		        dno = AttController.sc.nextInt();
		        valid = true; // 정상 입력이면 종료
		    } catch (InputMismatchException e) {
		        //System.out.println("숫자만 입력하세요!");
		        AttController.sc.nextLine(); // 잘못 입력된 토큰 버리기
		    }
		}
		List<AttDTO> list = attService.selectIsEarlyLeave(dno);
		AttView.printIsEarlyLeave(list);
	}

	@SuppressWarnings("unchecked")
	private void f_selectNoCheckInAbs() {
		
		int dno = 0;

		Object result = attService.selectNoCheckInAbs(dno);
		if(result instanceof String) {
			AttView.print((String) result);
			return;
		}
		
		boolean valid = false;
		while (!valid) {
		    System.out.print("과정번호를 입력하세요 >> ");
		    try {
		        dno = AttController.sc.nextInt();
		        valid = true; // 정상 입력이면 종료
		    } catch (InputMismatchException e) {
		        //System.out.println("숫자만 입력하세요!");
		        AttController.sc.nextLine(); // 잘못 입력된 토큰 버리기
		    }
		}
		
	    	result = attService.selectNoCheckInAbs(dno);
			AttView.printNoCheckInAbs((List<AttDTO>) result);
		
	}

	@SuppressWarnings("unchecked")
	private void f_selectIsLate() {
		int dno = 0;

		Object result = attService.selectIsLate(dno);
		if(result instanceof String) {
			AttView.print((String) result);
			return;
		}
		
		boolean valid = false;
		while (!valid) {
		    System.out.print("과정번호를 입력하세요 >> ");
		    try {
		        dno = AttController.sc.nextInt();
		        valid = true; // 정상 입력이면 종료
		    } catch (InputMismatchException e) {
		        //System.out.println("숫자만 입력하세요!");
		        AttController.sc.nextLine(); // 잘못 입력된 토큰 버리기
		    }
		}
		
	    	result = attService.selectIsLate(dno);
			AttView.printIsLate((List<AttDTO>) result);
		
	}

	private void f_selectNoCheckIn() {
		
		int dno = 0;
		boolean valid = false;

		while (!valid) {
		    System.out.print("과정번호를 입력하세요 >> ");
		    try {
		        dno = AttController.sc.nextInt();
		        valid = true; // 정상 입력이면 종료
		    } catch (InputMismatchException e) {
		        //System.out.println("숫자만 입력하세요!");
		        AttController.sc.nextLine(); // 잘못 입력된 토큰 버리기
		    }
		}

		
		//AttView.print(attService.selectNoCheckIn(dno));
		List<AttDTO> list = attService.selectNoCheckIn(dno);
		AttView.printNoCheckIn(list);
		
	}

	private  void f_login() {
//		System.out.println("empno>> ");
//		int empno = sc.nextInt();
		
		int empno = 0;
	    while (true) {
	        AttView.insertRequest("empno>> ");
	        try {
	            empno = sc.nextInt();
	            break;  // 정상 입력이면 반복 종료
	        } catch (InputMismatchException e) {
	            //System.out.println("숫자만 입력하세요!");
	            sc.nextLine(); // 잘못된 입력 버퍼 비우기
	        }
	    }
		
		System.out.println("password>> ");
		String password = sc.next();
		
		user = attService.login(empno,password);
		
		 if (user != null) {
	            System.out.println("로그인 성공! " + user.getEname() + "님 환영합니다.");
	            while(true) {
		            System.out.println("[입력] 1.입실 2.퇴실");
		            //int num = sc.nextInt();
		            
		            int num = 0;
		    	    while (true) {
		    	        //AttView.insertRequest("empno>> ");
		    	        try {
		    	            num = sc.nextInt();
		    	            break;  // 정상 입력이면 반복 종료
		    	        } catch (InputMismatchException e) {
		    	            //System.out.println("숫자만 입력하세요!");
		    	            sc.nextLine(); // 잘못된 입력 버퍼 비우기
		    	        }
		    	    }
		            
		            
		            if(num ==1) {
		            	
		            	f_insertAttendance1();
		            	break;
		            }
		            else if(num == 2) {
		            	f_insertAttendance2();

		            	break;
		            }
		            else {
		            	
		            }
	            }
	            
	            
	        } else {
	            System.out.println("로그인 실패! 사번 또는 비밀번호가 틀렸습니다.");
	        }

	}
	
	private void f_insertAttendance2() {
		String message = attService.insertAttendanceService2(user);
		AttView.print(message);
		
	}
	private  void f_insertAttendance1() {		
		String message = attService.insertAttendanceService1(user);
		AttView.print(message);

		
	}
	private  void f_insert() {
		AttDTO att = keyboard_insert();
		String message = attService.insertService(att);
		AttView.print(message);
	}
	private  AttDTO keyboard_insert() {
		AttDTO att = new AttDTO();
		
		int empno = 0;
	    while (true) {
	        AttView.insertRequest("empno>> ");
	        try {
	            empno = sc.nextInt();
	            break;  // 정상 입력이면 반복 종료
	        } catch (InputMismatchException e) {
	            //System.out.println("숫자만 입력하세요!");
	            sc.nextLine(); // 잘못된 입력 버퍼 비우기
	        }
	    }		
		
		AttView.insertRequest("ename>>");
		String ename = sc.next();
		
		AttView.insertRequest("phone>>");
		String phone = sc.next();
		
//		AttView.insertRequest("deptno");
//		int deptno = sc.nextInt();
		
		
		int deptno = 0;
	    while (true) {
	        AttView.insertRequest("deptno>> ");
	        try {
	            deptno = sc.nextInt();
	            break;  // 정상 입력이면 반복 종료
	        } catch (InputMismatchException e) {
	            //System.out.println("숫자만 입력하세요!");
	            sc.nextLine(); // 잘못된 입력 버퍼 비우기
	        }
	    }
		
		
		
		AttView.insertRequest("password>>");
		String password = sc.next();
		
		att.setEmpno(empno);
		att.setEname(ename);
		att.setPhone(phone);
		att.setDeptno(deptno);
		att.setPassword(password);
		return att;
	}
	
	private  void f_selectAll() {
		//AttView.print(attService.selectAll());
		List<AttDTO> list = attService.selectAll();
		AttView.printEmpList(list);
		
	}
	private void f_selectAllatt() {
		List<AttDTO> list = attService.selectAllatt();
		AttView.printAttendanceList(list);
	}
}
