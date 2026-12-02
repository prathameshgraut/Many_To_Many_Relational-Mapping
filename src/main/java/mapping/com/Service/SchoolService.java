package mapping.com.Service;

import java.util.List;

public interface SchoolService {
	
	public void saveSchool(int tId,int sId , int cId);
	
	List<Object[]> getAllRecord();
	
	List<Object[]> getAllt_idc_id();

}
