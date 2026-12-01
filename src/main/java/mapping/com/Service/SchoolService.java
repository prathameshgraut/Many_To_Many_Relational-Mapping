package mapping.com.Service;

import java.util.List;

public interface SchoolService {
	
	public void saveSchool(int tId,int sId);
	
	List<Object[]> getAllRecord();

}
