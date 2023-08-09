package org.springblade;

import org.junit.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springblade.core.test.BladeBootTest;
import org.springblade.core.test.BladeSpringExtension;
//import org.springblade.entity.ScanMessage;
//import org.springblade.mapper.ScanMapper;
import org.springblade.stream.producer.DefaultSendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author HDU-AIOT-WuHD
 * @date 2023/7/27 19:54
 **/

@ExtendWith(BladeSpringExtension.class)
@SpringBootTest(classes = StreamMQApplication.class)
@BladeBootTest(appName = "stream-mq", profile = "test", enableLoader = true)
public class StreamMQApplicationTest {

//	@Autowired
//	private ScanMapper scanMapper;
	@Test
	public void contextLoad(){

	}

	@Autowired
	private DefaultSendService defaultSendService;

	@Test
	public void producer() {

		//scanMapper.insert(ScanMessage.defaultMessage());

	}
}
