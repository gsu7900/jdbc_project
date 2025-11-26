package emp;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import com.shinhan.util.DBUtil;
import com.shinhan.util.DateUtil;

//사용자요청--->Controller--->Service--->DAO--->DB
//사용자에게 응답<---Controller가 View통해 
         
public class EmpController {
	static Scanner sc = new Scanner(System.in);
	static EmpService empService = new EmpService();
	public static void main(String[] args) {
		boolean isStop = false;
		while(!isStop) {
			EmpView.menu();
			int job = sc.nextInt();
			switch(job) {
			case 1->{f_selectAll();}
			case 2->{f_selectByEmpId();}
			case 3->{f_selectByDeptId();}
			case 4->{f_selectByCondition();}
			case 5->{f_insert();}
			case 6->{f_insertRequired();}
			case 7->{f_update();}
			case 8->{f_delete();}
			case 99->{isStop=true;}
			default->{System.out.println("잘못선택");}
			}			
		}
	}
	private static void f_delete() {
		EmpView.insertRequest("삭제하고자 직원번호)>>");
		int empId = sc.nextInt();
		EmpDTO emp = empService.selectById(empId);
		EmpView.print(emp);
		String message = empService.deleteService(empId);
		EmpView.print(message);
	}
	private static void f_update() {
		//수정하고자하는 칼럼은 입력하고 원하지않으면 SKIP하자 
		EmpView.insertRequest("수정하고자 직원번호)>>");
		int empId = sc.nextInt();
		EmpDTO emp = empService.selectById(empId);
		EmpView.print(emp);
		
		sc.nextLine(); //앞부분의 nextInt()의 뒷부분(enter)버림 
		EmpDTO emp2 = keyboard_insert2();
		emp2.setEmployee_id(empId);
		String message = empService.updateService(emp2);
		EmpView.print(message);
	}
	private static void f_insertRequired() {
		//필수칼럼만 입력해보기 
		EmpView.insertRequest("직원번호)>>");
		int empId = sc.nextInt();
		EmpView.insertRequest("last_name)>>");
		String lname = sc.next();
		EmpView.insertRequest("email>>");
		String email = sc.next();
		EmpView.insertRequest("hire_date>>");
		Date hdate = DateUtil.convertSQLDate(sc.next());		
		EmpView.insertRequest("job_id>>");
		String job_id = sc.next();
	 	
		EmpDTO emp = new EmpDTO();
		emp.setEmployee_id(empId);
		emp.setLast_name(lname);
		emp.setEmail(email);
		emp.setHire_date(hdate);
		emp.setJob_id(job_id);
		String message = empService.insertService(emp);
		EmpView.print(message);		
		
	}
	private static void f_insert() {
		//11개의 칼럼을 입력
		EmpDTO emp = keyboard_insert();				
		String message = empService.insertService(emp);
		EmpView.print(message);		
	}
	private static EmpDTO keyboard_insert() {
		EmpDTO emp = new EmpDTO();
		EmpView.insertRequest("직원번호)>>");
		int empId = sc.nextInt();
		EmpView.insertRequest("firs_name)>>");
		String fname = sc.next();
		EmpView.insertRequest("last_name)>>");
		String lname = sc.next();
		EmpView.insertRequest("email>>");
		String email = sc.next();
		EmpView.insertRequest("phone>>");
		String phone = sc.next();
		EmpView.insertRequest("hire_date>>");
		Date hdate = DateUtil.convertSQLDate(sc.next());		
		EmpView.insertRequest("job_id>>");
		String job_id = sc.next();
		EmpView.insertRequest("salary>>");
		double salary = sc.nextDouble();
		EmpView.insertRequest("commission)>>");
		double comm = sc.nextDouble();
		EmpView.insertRequest("manager>>");
		int managerId = sc.nextInt();
		EmpView.insertRequest("dept>>");
		int deptId = sc.nextInt();
		emp.setCommission_pct(comm);
		emp.setDepartment_id(deptId);
		emp.setEmail(email);
		emp.setEmployee_id(empId);
		emp.setFirst_name(fname);
		emp.setHire_date(hdate);
		emp.setJob_id(job_id);
		emp.setLast_name(lname);
		emp.setManager_id(managerId);
		emp.setPhone_number(phone);
		emp.setSalary(salary);
		return emp;
	}
	
	//update에 사용
	private static EmpDTO keyboard_insert2() {
		EmpDTO emp = new EmpDTO();
		EmpView.insertRequest("변경할 firs_name>>");
		String fname = sc.nextLine();
		EmpView.insertRequest("last_name>>");
		String lname = sc.nextLine();
		EmpView.insertRequest("email>>");
		String email = sc.nextLine();
		EmpView.insertRequest("phone>>");
		String phone = sc.nextLine();
		EmpView.insertRequest("job_id>>");
		String job_id = sc.nextLine();
		
		EmpView.insertRequest("hire_date>>");
		String data = sc.nextLine();
		Date hdate = null;
		if(!data.trim().isEmpty()) {
			hdate = DateUtil.convertSQLDate(data);
		} 
		EmpView.insertRequest("salary>>");
		data = sc.nextLine();
		Double salary = null; 
		if(!data.trim().isEmpty()) {
			salary = Double.parseDouble(data);
		}
				 
		EmpView.insertRequest("commission)>>");
		data = sc.nextLine();
		Double comm= null;
		if(!data.trim().isEmpty()) {
			comm = Double.parseDouble(data);
		}
		 
		EmpView.insertRequest("manager>>");
		data = sc.nextLine();
		Integer managerId = null;
		if(!data.trim().isEmpty()) {
			managerId = Integer.parseInt(data);
		}
	 	
		EmpView.insertRequest("dept>>");
		data = sc.nextLine();
		Integer deptId = null;
		if(!data.trim().isEmpty()) {
			deptId = Integer.parseInt(data);
		}
		
		emp.setCommission_pct(comm);
		emp.setDepartment_id(deptId);
		emp.setEmail(email);
		emp.setFirst_name(fname);
		emp.setHire_date(hdate);
		emp.setJob_id(job_id);
		emp.setLast_name(lname);
		emp.setManager_id(managerId);
		emp.setPhone_number(phone);
		emp.setSalary(salary);
		return emp;
	}
	
	
	private static void f_selectByCondition() {
		EmpView.insertRequest("조회할 부서ID(60)>>");
		int deptId = sc.nextInt();
		
		EmpView.insertRequest("조회할 Job_ID(IT_PROG)>>");
		String jobId = sc.next();
		
		EmpView.insertRequest("조회할 salary(이상:5000)>>");
		double sal = sc.nextDouble();
		
		EmpView.insertRequest("조회할 입사일(2005-01-01)>>");
		String sDate = sc.next();
		Date hdate = DateUtil.convertSQLDate(sDate);
		
		List<EmpDTO> empList = 
			empService.selectByCondition(deptId, jobId, sal, hdate);
		EmpView.print(empList);
		
	}
	private static void f_selectByDeptId() {
		EmpView.insertRequest("조회할 부서ID>>");
		int deptId = sc.nextInt();
		List<EmpDTO> empList = empService.selectByDept(deptId);
		EmpView.print(empList);
		
	}
	private static void f_selectByEmpId() {
		EmpView.insertRequest("조회할 직원ID>>");
		int empId = sc.nextInt();
		EmpDTO emp = empService.selectById(empId);
		EmpView.print(emp);
		
	}
	private static void f_selectAll() {
		EmpView.print(empService.selectAll());		
	}

}










