package emp;

import java.sql.Date;
import java.util.List;

//Controller--->Service--->DAO
//         <----       <----   
public class EmpService {
	
	EmpDAO empDAO = new EmpDAO();
	
	// 특정부서 + 직책(job_id) + 급여(이상) + 입사일(이후) 직원조회
	public List<EmpDTO> selectByCondition(int deptId, String jobId, double salary, Date hdate) {
		return empDAO.selectByCondition(deptId, jobId, salary, hdate);
	}

	// 특정부서의 직원조회
	public List<EmpDTO> selectByDept(int deptId) {
		return empDAO.selectByDept(deptId);
	}

	// 특정직원조회
	public EmpDTO selectById(int empid) {
		return empDAO.selectById(empid);
	}
	// 모든직원조회
	public List<EmpDTO> selectAll() {
		return empDAO.selectAll();
	}

	public String insertService(EmpDTO emp) {
		// TODO Auto-generated method stub
		return empDAO.insert(emp);
	}
	public String insertService2(EmpDTO emp) {
		// TODO Auto-generated method stub
		return empDAO.insert2(emp);
	}

	public String updateService(EmpDTO emp) {
		// TODO Auto-generated method stub
		return empDAO.update(emp);
	}

	public String deleteService(int empId) {
		return empDAO.delete(empId);
		
	}
	
		 
}











