package emp;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.shinhan.util.DBUtil;
import com.shinhan.util.DateUtil;

//DAO(Data Access Object) : Service에서 요청받아서 DB요청보내고 받은것은 Service에 응답
public class EmpDAO {

	
	//Transaction : 하나의 논리적인 작업단위
	//.....Commit/1.insert/2.update/3.delete/Rollback ==>1,2,3을 되돌리기  
	//.....Commit/1.insert/2.update/3.delete/Commit;  ==>1,2,3을 DB에 반영(저장)
	
	
	// 특정부서 + 직책(job_id) + 급여(이상) + 입사일(이후) 직원조회
	public List<EmpDTO> selectByCondition(int deptId, String jobId, double salary, Date hdate) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from employees " 
				+ " where department_id = ? " 
				+ " and job_id = ?" 
				+ " and salary >= ?"
				+ " and hire_date >= ?";
		List<EmpDTO> emplist = new ArrayList<EmpDTO>();
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setInt(1, deptId);
			st.setString(2, jobId);
			st.setDouble(3, salary);
			st.setDate(4, hdate);
			rs = st.executeQuery();
			while (rs.next()) {
				EmpDTO emp = makeEmp(rs);
				emplist.add(emp);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return emplist;
	}

	// 특정부서의 직원조회
	public List<EmpDTO> selectByDept(int deptId) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from employees where department_id = ? ";
		List<EmpDTO> emplist = new ArrayList<EmpDTO>();
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setInt(1, deptId);
			rs = st.executeQuery();
			while (rs.next()) {
				EmpDTO emp = makeEmp(rs);
				emplist.add(emp);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return emplist;
	}

	// 특정직원조회
	public EmpDTO selectById(int empid) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from employees where employee_id=?";
		EmpDTO emp = null;
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setInt(1, empid);
			rs = st.executeQuery();
			while (rs.next()) {
				emp = makeEmp(rs);

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return emp;
	}

	// 모든직원조회
	public List<EmpDTO> selectAll() {
		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		String sql = "select * from employees";
		List<EmpDTO> emplist = new ArrayList<EmpDTO>();
		try {
			conn = DBUtil.dbConnect();
			st = conn.createStatement();
			rs = st.executeQuery(sql);
			while (rs.next()) {
				EmpDTO emp = makeEmp(rs);
				emplist.add(emp);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return emplist;
	}

	private EmpDTO makeEmp(ResultSet rs) throws SQLException {
		EmpDTO emp = new EmpDTO();
		emp.setCommission_pct(rs.getDouble("Commission_pct"));
		emp.setDepartment_id(rs.getInt("Department_id"));
		emp.setEmail(rs.getString("Email"));
		emp.setEmployee_id(rs.getInt("Employee_id"));
		emp.setFirst_name(rs.getString("first_name"));
		emp.setHire_date(rs.getDate("hire_date"));
		emp.setJob_id(rs.getString("Job_id"));
		emp.setLast_name(rs.getString("Last_name"));
		emp.setManager_id(rs.getInt("Manager_id"));
		emp.setPhone_number(rs.getString("Phone_number"));
		emp.setSalary(rs.getDouble("Salary"));
		return emp;
	}

	//모두입력시, 필수칼럼입력시 
 	public String insert(EmpDTO emp) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "insert into employees(EMPLOYEE_ID "
				+ ",FIRST_NAME      "
				+ ",LAST_NAME       "
				+ ",EMAIL           "
				+ ",PHONE_NUMBER    "
				+ ",HIRE_DATE       "
				+ ",JOB_ID          "
				+ ",SALARY          "
				+ ",COMMISSION_PCT  "
				+ ",MANAGER_ID       "
				+ ",DEPARTMENT_ID    ) values(?,?,?,?,?,?,?,?,?,?,?)";
		
		
		try {
			conn = DBUtil.dbConnect();
			//default : conn.setAutoCommit(true);
			st = conn.prepareStatement(sql);
			st.setInt(1, emp.getEmployee_id());
			st.setString(2, emp.getFirst_name());
			st.setString(3, emp.getLast_name());
			st.setString(4, emp.getEmail());
			st.setString(5, emp.getPhone_number());
			st.setDate(6, emp.getHire_date());
			st.setString(7, emp.getJob_id());
			//null=>null.doubleValue()
			st.setObject(8, emp.getSalary());
			st.setObject(9, emp.getCommission_pct());
			st.setObject(10,emp.getManager_id());
			st.setObject(11,emp.getDepartment_id());
			//result에는 영향을 받은 건수 
			int result = st.executeUpdate();//insert, delete,update는 executeUpdate()
			message = result + "건 입력";
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		
		
		return message;
	}
 	public String insert2(EmpDTO emp) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "insert into employees(EMPLOYEE_ID "
				+ ",LAST_NAME       "
				+ ",EMAIL           "
				+ ",HIRE_DATE       "
				+ ",JOB_ID    ) values(?,?,?,?,?)";
		
		
		try {
			conn = DBUtil.dbConnect();
			//default : conn.setAutoCommit(true);
			st = conn.prepareStatement(sql);
			st.setInt(1, emp.getEmployee_id());
			st.setString(2, emp.getLast_name());
			st.setString(3, emp.getEmail());
			st.setDate(4, emp.getHire_date());
			st.setString(5, emp.getJob_id());
			//result에는 영향을 받은 건수 
			int result = st.executeUpdate();//insert, delete,update는 executeUpdate()
			message = result + "건 입력";
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		
		
		return message;
	}

	public String update(EmpDTO emp) {
		System.out.println("수정할emp:" + emp);
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		StringBuffer sb = new StringBuffer("update employees set ");
		List<Object> valueList = new ArrayList<Object>();
		
		makeStringBuffer(emp.getFirst_name(),"first_name",sb, valueList );
		makeStringBuffer(emp.getLast_name(),"last_name",sb, valueList );
		makeStringBuffer(emp.getEmail(),"email",sb, valueList );
		makeStringBuffer(emp.getPhone_number(),"phone_number",sb, valueList );
		makeStringBuffer(emp.getHire_date(),"hire_date",sb, valueList );
		makeStringBuffer(emp.getJob_id(),"job_id",sb, valueList );
		makeStringBuffer(emp.getSalary(),"salary",sb, valueList );
		makeStringBuffer(emp.getCommission_pct(),"commission_pct",sb, valueList );
		makeStringBuffer(emp.getManager_id(),"manager_id",sb, valueList );
		makeStringBuffer(emp.getDepartment_id(),"department_id",sb, valueList );
	
		if(valueList.size()==0) return "수정할 data가 없음";
		
		
		//마지막,는 지우고 where절 추가 
		sb.deleteCharAt(sb.length()-1);
		sb.append(" where employee_id = ?");	 
		
		String sql = sb.toString();

		
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			int i=0;
			for(; i<valueList.size() ;i++) {				
				st.setObject(i+1, valueList.get(i));
				 
			}
			st.setObject(i+1, emp.getEmployee_id());
			int result = st.executeUpdate(); //DML(insert,delete,update)
			message = result + "건 수정";
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		return message;
	}

	private void makeStringBuffer(Object data,String colName, StringBuffer sb, List<Object> valueList) {
		if(data!="" && data!=null) {
			sb.append(colName + "=?,");
			valueList.add(data);
		}
		
	}

	public String delete(int empId) {		 
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "delete from employees where employee_id = ?";		 
		try {
			conn = DBUtil.dbConnect();
			conn.setAutoCommit(false); //기본은 AutoCommit이다. 
			st = conn.prepareStatement(sql);
			st.setInt(1, empId);
	 		int result = st.executeUpdate();
			message = result + "건 삭제";
			conn.commit();
		} catch (SQLException e) {
			e.printStackTrace();
			try {
				conn.rollback();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		} finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		return message;
	}
 	
}













