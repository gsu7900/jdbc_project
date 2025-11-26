package Attendance;

import java.util.List;

public class AttService {
	AttDAO attDAO = new AttDAO();
	
	public List<AttDTO> selectNoCheckOut(int dno) {
		// TODO Auto-generated method stub
		return attDAO.selectNoCheckOut(dno);
	}
	
	public Object selectNoCheckInAbs(int dno) {
		// TODO Auto-generated method stub
		return attDAO.selectNoCheckInAbs(dno);
	}
	
	public List<AttDTO> selectIsEarlyLeave(int dno) {
		// TODO Auto-generated method stub
		return attDAO.selectIsEarlyLeave(dno);
	}
	
	public Object selectIsLate(int dno) {
		// TODO Auto-generated method stub
		return attDAO.selectIsLate(dno);
	}
	
	public List<AttDTO> selectNoCheckIn(int dno) {
		// TODO Auto-generated method stub
		return attDAO.selectNoCheckIn(dno);
	}
	
	public List<AttDTO> selectAll(){
		return attDAO.selectAll();
	}
	
	public List<AttDTO> selectAllatt() {
		// TODO Auto-generated method stub
		return attDAO.selectAllatt();
	}

	public String insertService(AttDTO att) {
		// TODO Auto-generated method stub
		return AttDAO.insert(att);
	}
	
	public AttDTO login(int empno, String password) {
        return attDAO.login(empno, password);
    }

	public String insertAttendanceService1(AttDTO att) {
		// TODO Auto-generated method stub
		return AttDAO.insertAttendance1(att);
	}
	public String insertAttendanceService2(AttDTO att) {
		// TODO Auto-generated method stub
		return AttDAO.insertAttendance2(att);
	}

	public String deleteService(AttDTO att) {
		// TODO Auto-generated method stub
		return AttDAO.delete(att);
	}

	

	

	

	

	

	
}
