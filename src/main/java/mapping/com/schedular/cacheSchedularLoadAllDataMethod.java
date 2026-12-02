package mapping.com.schedular;

import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import mapping.com.cache.courseCache;

@Component
public class cacheSchedularLoadAllDataMethod {
	
	@Autowired
	courseCache courseCache;
	
	@Scheduled(fixedDelay = 1000 , initialDelay = 5000 , timeUnit = TimeUnit.MILLISECONDS)
	public void ExecutedLoadMethods() {
		courseCache.loadAllCourse();
	}

}
