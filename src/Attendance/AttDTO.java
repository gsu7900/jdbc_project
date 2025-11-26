package Attendance;

//import java.sql.Date;
//import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@Data
@NoArgsConstructor
@ToString(exclude = "password")
public class AttDTO {
	private Integer empno;  
	private String ename;
	private String phone;     
	private Integer deptno;   
	private String password;
	
	private String dname;
	
	private String today;
	//private String pk_id;
	private String CheckIn;
	private String IS_LATE;
	private String CheckOut;
	private String IS_EARLY_LEAVE;

}