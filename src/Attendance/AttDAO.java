package Attendance;

import java.sql.Connection;
//import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
//import java.sql.Time;
//import java.time.LocalTime;
//import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import com.shinhan.util.DBUtil;

public class AttDAO {
	static String startTime = "09:10:00";
	static String endTime = "17:50:00";
	
	// 모든직원 조회
	public List<AttDTO> selectAll(){
		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		String sql = """
				select empno,ename,phone,e.deptno, dname 
				from emp e, dept d
				where e.deptno = d.deptno(+)
				order by e.deptno, empno
				""";
		//String sql = "select empno,ename,phone,deptno from emp";
		
		List<AttDTO> attlist = new ArrayList<AttDTO>();
		try {
			conn = DBUtil.dbConnect();
			st= conn.createStatement();
			rs= st.executeQuery(sql);
			while(rs.next()) {
				AttDTO att = makeAtt(rs);
				attlist.add(att);
			}
		}catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return attlist;
	}
	
	public List<AttDTO> selectAllatt() {

		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		String sql = "select * from attendance order by today desc, empno";
		
		List<AttDTO> attlist = new ArrayList<AttDTO>();
		try {
			conn = DBUtil.dbConnect();
			st= conn.createStatement();
			rs= st.executeQuery(sql);
			while(rs.next()) {
				AttDTO att = makeAtt2(rs);
				attlist.add(att);
			}
		}catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return attlist;
	
	}
	
	public List<AttDTO> selectNoCheckOut(int dno) {

		Connection conn = null;
		PreparedStatement  st = null;
		ResultSet rs = null;
		String sql = """
				select e.empno, ename, phone
				from emp e, attendance a
				where e.empno = a.empno(+)
				and deptno = ?
				AND TRUNC(today(+)) = TRUNC(SYSDATE)
				and checkIn is not null
				and checkout is null
				order by empno
				""";
		
		List<AttDTO> attlist = new ArrayList<AttDTO>();
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			//dno <- controller 에서 받음
			st.setInt(1, dno);
			
			rs= st.executeQuery();
			while(rs.next()) {
				AttDTO att = makeAttNCI(rs);//재활용
				attlist.add(att);
			}
		}catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return attlist;
	
	}
	
	public Object selectNoCheckInAbs(int dno) {
		Connection conn = null;
		PreparedStatement  st = null;
		ResultSet rs = null;
		
		//현재시간 가져오기
		//String startTime = "09:10:00";
		//String endTime = "17:50:00";
		String currentTime = null;
		
		try {
	        conn = DBUtil.dbConnect();
	        st = conn.prepareStatement("SELECT TO_CHAR(SYSDATE,'HH24:MI:SS') FROM dual");
	        rs = st.executeQuery();
	        if (rs.next()) {
	        	currentTime = rs.getString(1);
	        }
	        st.close();   // 재사용 위해 닫기
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
		if(currentTime.compareTo(endTime)<0) {
			String message = "17:50 이전입니다.";
			return message;
		}
		
		
		
		String sql = """
				select e.empno, ename, phone
				from emp e, attendance a
				where e.empno = a.empno(+)
				and deptno = ?
				AND TRUNC(today(+)) = TRUNC(SYSDATE)
				and checkIn is null
				order by empno
				""";
		
		List<AttDTO> attlist = new ArrayList<AttDTO>();
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			//dno <- controller 에서 받음
			st.setInt(1, dno);
			
			rs= st.executeQuery();
			while(rs.next()) {
				AttDTO att = makeAttNCI(rs);
				attlist.add(att);
			}
		}catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return attlist;
	}
	
	public List<AttDTO> selectIsEarlyLeave(int dno) {

		Connection conn = null;
		PreparedStatement  st = null;
		ResultSet rs = null;
		String sql = """
				select e.empno, ename, phone, checkOut
				from emp e, attendance a
				where e.empno = a.empno(+) 
				and deptno = ?
				AND TRUNC(today(+)) = TRUNC(SYSDATE)
				and IS_EARLY_LEAVE  is not null
				order by empno
				""";
		
		List<AttDTO> attlist = new ArrayList<AttDTO>();
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			//dno <- controller 에서 받음
			st.setInt(1, dno);
			
			rs= st.executeQuery();
			while(rs.next()) {
				AttDTO att = makeAttIEL(rs);
				attlist.add(att);
			}
		}catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return attlist;
	
	}
	
	private AttDTO makeAttIEL(ResultSet rs) throws SQLException {

		AttDTO att = new AttDTO();
		//select e.empno, ename, phone, checkOut

		att.setEmpno(rs.getInt(1));
		att.setEname(rs.getString(2));
		att.setPhone(rs.getString(3));
		att.setCheckOut(rs.getString(4));

		return att;
	
	}
///////////////////////////////////////////////////////////////////////////////
	public Object selectIsLate(int dno) {
		Connection conn = null;
		PreparedStatement  st = null;
		ResultSet rs = null;
		String sql = """
				select e.empno, ename, phone, checkIn
				from emp e, attendance a
				where  e.empno = a.empno(+) 
				and deptno = ?
				AND TRUNC(today) = TRUNC(SYSDATE)
				and is_late is not null
				order by empno
				""";
		
		//현재시간 가져오기
		//String startTime = "09:10:00";
		//String endTime = "17:50:00";
		String currentTime = null;
		
		try {
	        conn = DBUtil.dbConnect();
	        st = conn.prepareStatement("SELECT TO_CHAR(SYSDATE,'HH24:MI:SS') FROM dual");
	        rs = st.executeQuery();
	        if (rs.next()) {
	        	currentTime = rs.getString(1);
	        }
	        st.close();   // 재사용 위해 닫기
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
		if(currentTime.compareTo(startTime)<0) {
			String message = "09:10 이전입니다.";
			return message;
		}
		
		List<AttDTO> attlist = new ArrayList<AttDTO>();
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			//dno <- controller 에서 받음
			st.setInt(1, dno);
			
			rs= st.executeQuery();
			while(rs.next()) {
				AttDTO att = makeAttIL(rs);
				attlist.add(att);
			}
		}catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return attlist;
	}
	
	private AttDTO makeAttIL(ResultSet rs) throws SQLException {
		AttDTO att = new AttDTO();
		//select e.empno, ename, phone, checkIn

		att.setEmpno(rs.getInt(1));
		att.setEname(rs.getString(2));
		att.setPhone(rs.getString(3));
		att.setCheckIn(rs.getString(4));

		return att;
	}

	public List<AttDTO> selectNoCheckIn(int dno) {
		Connection conn = null;
		PreparedStatement  st = null;
		ResultSet rs = null;
		String sql = """
				select e.empno, ename, phone
				from emp e, attendance a
				where e.empno = a.empno(+)
				and deptno = ?
				AND TRUNC(today(+)) = TRUNC(SYSDATE)
				and checkIn is null
				order by empno
				""";
		
		List<AttDTO> attlist = new ArrayList<AttDTO>();
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			//dno <- controller 에서 받음
			st.setInt(1, dno);
			
			rs= st.executeQuery();
			while(rs.next()) {
				AttDTO att = makeAttNCI(rs);
				attlist.add(att);
			}
		}catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return attlist;
	}

	private AttDTO makeAtt(ResultSet rs) throws SQLException {
		AttDTO att = new AttDTO();
		att.setEmpno(rs.getInt(1));
		att.setEname(rs.getString(2));
		att.setPhone(rs.getString(3));
		att.setDeptno(rs.getInt(4));
		att.setDname(rs.getString(5));
		
		//att.setPassword(rs.getString(6)); //toString만 바꾸기
		
		return att;
	}
	private AttDTO makeAtt2(ResultSet rs) throws SQLException {
		AttDTO att = new AttDTO();
		att.setEmpno(rs.getInt(1));
		att.setToday(rs.getString(2));
		att.setCheckIn(rs.getString(3));
		att.setIS_LATE(rs.getString(4));
		att.setCheckOut(rs.getString(5));
		att.setIS_EARLY_LEAVE(rs.getString(6));
		return att;
	}
	private AttDTO makeAttNCI(ResultSet rs) throws SQLException {
		AttDTO att = new AttDTO();
//		select e.empno, ename, phone

		att.setEmpno(rs.getInt(1));
		att.setEname(rs.getString(2));
		att.setPhone(rs.getString(3));

		return att;
	}
	
	public static String insertAttendance1(AttDTO att) {	//입실
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;

		//String startTime = "09:10:00";
		//String endTime = "17:50:00";

		
		//현재시간 가져오기
		String is_late = null;
		
		try {
	        conn = DBUtil.dbConnect();
	        st = conn.prepareStatement("SELECT TO_CHAR(SYSDATE,'HH24:MI:SS') FROM dual");
	        ResultSet rs = st.executeQuery();
	        if (rs.next()) {
	            is_late = rs.getString(1);
	        }
	        st.close();   // 재사용 위해 닫기
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
        //이미 입실했는지 체크해서 있다면 이미입실메시지, insert막기 
		String sqlCheck = "SELECT checkin FROM attendance WHERE empno = ? and TRUNC(today) = TRUNC(SYSDATE)";
		try {
			st = conn.prepareStatement(sqlCheck);			
			st.setInt(1, att.getEmpno());
			ResultSet rs = st.executeQuery();
			if (rs.next()) {      // 결과가 있을 때
				message = "이미 입실함";
			    return message;
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String sql = """
				
				insert into attendance(empno, today, checkin, is_late)
				values(?, sysdate, TO_CHAR(SYSDATE, 'HH24:MI:SS') ,? )
				""";
		
		conn = DBUtil.dbConnect();
		try {
			st = conn.prepareStatement(sql);
			
			st.setInt(1, att.getEmpno());
			if(is_late.compareTo(startTime) > 0) {//지각
				
				if(is_late.compareTo(endTime)>0) {//퇴실시간이후 입실불가
					message = "퇴실시간 이후 입실할 수 없습니다.";
					return message;
				}
				
				st.setString(2, is_late);
			}else {st.setString(2, null);}
			
			//st.setDate(2, att.getToday());
			//Date d1 = new Date(new java.util.Date().getTime());

			
//			int result = st.executeUpdate();
//			message = result + "건 입력";
			st.executeUpdate();
			message = "입실 완료";
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		
		return message;
	}
	
	public static String insertAttendance2(AttDTO att) {	//퇴실
		
		
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		//String startTime = "09:10:00";
		//String endTime = "17:50:00";
		String sql = null;
		
		//이미 입실되어있는지 ? 있으면 퇴실, 없다면 불가 ///////////////////////////////////////////////////////
				String sqlCheck = "SELECT checkin FROM attendance WHERE empno = ?";
				try {
					conn = DBUtil.dbConnect();
					st = conn.prepareStatement(sqlCheck);			
					st.setInt(1, att.getEmpno());
					ResultSet rs = st.executeQuery();
					if (!rs.next()) {      // 결과가 없다면
						message = "입실 기록이 없습니다.";
					    return message;
					}
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		
		//이미 퇴실했는지 체크해서 있다면 이미퇴실함메시지, insert막기 
		String sqlCheck2 = "SELECT checkout FROM attendance WHERE empno = ? and TRUNC(today) = TRUNC(SYSDATE) and checkout is not null";
		try {
			st = conn.prepareStatement(sqlCheck2);			
			st.setInt(1, att.getEmpno());
			ResultSet rs = st.executeQuery();
			if (rs.next()) {      // 결과가 있을 때
				message = "이미 퇴실함";
			    return message;
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		//현재시간 가져오기
		String is_early_leave = null;
		
		try {
	        conn = DBUtil.dbConnect();
	        st = conn.prepareStatement("SELECT TO_CHAR(SYSDATE,'HH24:MI:SS') FROM dual");
	        ResultSet rs = st.executeQuery();
	        if (rs.next()) {
	        	is_early_leave = rs.getString(1);
	        }
	        st.close();   // 재사용 위해 닫기
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
		
		//09:10 이전 퇴실
		if(is_early_leave.compareTo(startTime)<0) {
			message = "09:10 이전에 퇴실할수 없습니다.";
		    return message;
		}
		
		if(is_early_leave.compareTo(endTime) < 0) {
			sql = """
					
					UPDATE attendance
					SET 
						checkout = TO_CHAR(SYSDATE, 'HH24:MI:SS'),
						is_early_leave= TO_CHAR(SYSDATE, 'HH24:MI:SS')
					WHERE empno = ?
					""";
		}else {
			sql = """
					
					UPDATE attendance
					SET 
						checkout = TO_CHAR(SYSDATE, 'HH24:MI:SS')
						
					WHERE empno = ?
					""";
		}
		
		conn = DBUtil.dbConnect();
		try {
			st = conn.prepareStatement(sql);
			
			st.setInt(1, att.getEmpno());
			
//			int result = st.executeUpdate();
//			message = result + "건 입력";
			st.executeUpdate();
			message = "퇴실 완료";
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		
		return message;
	}
	
	

	public static String insert(AttDTO att) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = """
				insert into emp(
				empno,
				ename,
				phone,
				deptno,
				password
				)values(?,?,?,?,?)
				""";
		
		conn = DBUtil.dbConnect();
		try {
			st = conn.prepareStatement(sql);
			st.setInt(1, att.getEmpno());
			st.setString(2, att.getEname());
			st.setString(3, att.getPhone());
			st.setInt(4, att.getDeptno());
			st.setString(5, att.getPassword());
			
			
			int result = st.executeUpdate();
			message = result + "건 입력";
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		
		return message;
	}
	
	public AttDTO login(int empno, String password) {
	    Connection conn = null;
	    PreparedStatement pst = null;
	    ResultSet rs = null;

	    String sql = "SELECT empno, ename FROM emp WHERE empno = ? AND password = ?";

	    try {
	        conn = DBUtil.dbConnect();
	        pst = conn.prepareStatement(sql);
	        pst.setInt(1, empno);
	        pst.setString(2, password);

	        rs = pst.executeQuery();
	        
	        if(rs.next()) {
	            AttDTO dto = new AttDTO();
	            dto.setEmpno(rs.getInt("empno"));
	            dto.setEname(rs.getString("ename"));
	            return dto;   // 로그인 성공
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        DBUtil.dbDisconnect(conn, pst, rs);
	    }
	    return null; // 로그인 실패
	}

	public static String delete(AttDTO att) {

		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = """
						delete from emp where empno = ? and password = ?
					""";
		
		conn = DBUtil.dbConnect();
		try {
			st = conn.prepareStatement(sql);
			st.setInt(1, att.getEmpno());
			st.setString(2, att.getPassword());
			
			
			int result = st.executeUpdate();
			message = result + "건 삭제";
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		
		return message;
	
	}

	

	

	

	

	

	


}
