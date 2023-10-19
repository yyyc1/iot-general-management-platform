package org.springblade.iotdevice.modelmapper;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import org.springblade.iotdevice.constant.DeviceMessageTypeEnum;
import org.springblade.iotdevice.constant.DeviceMessageTypeHandler;
import org.springblade.iotdevice.constant.DeviceTypeEnum;
import org.springblade.iotdevice.dto.MessageDTO;
import org.springblade.iotdevice.entity.RoboticArmMessage;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;

import org.modelmapper.AbstractConverter;
import org.modelmapper.Converter;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.text.SimpleDateFormat;
import java.util.Date;

import static com.baomidou.mybatisplus.annotation.IdType.AUTO;


@Configuration
public class ModelMapperConfig {
	private Converter<Date, String> dateToStringConverter = new AbstractConverter<Date, String>() {
		@Override
		protected String convert(Date date) {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

			return date == null ? null : simpleDateFormat.format(date);
		}
	};

	@Bean
	@Qualifier("deviceModelMapper")
	public ModelMapper deviceModelMapper() {
		ModelMapper modelMapper = new ModelMapper();

		// 官方配置说明： http://modelmapper.org/user-manual/configuration/
		// 完全匹配
		modelMapper.getConfiguration().setFullTypeMatchingRequired(true);

		// 匹配策略使用严格模式
		modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

		modelMapper.addConverter(dateToStringConverter);

		configRoboticArmMessage(modelMapper);

		return modelMapper;
	}
	private void configRoboticArmMessage(ModelMapper modelMapper){
		//src,dst
		/*
		private Integer tenantId;
		private Date createdAt;
		 */
		/*
		private Date time;上传时间

		private DeviceTypeEnum deviceType;
		private DeviceMessageTypeEnum msgType;
		private String url;
		private double[][] coordinates;
		*/
		modelMapper.typeMap(RoboticArmMessage.class, MessageDTO.class)
			.addMappings(mapper->mapper.map(RoboticArmMessage::getProcessedImgURL,MessageDTO::setUrl))
			.addMappings(mapper->mapper.map(RoboticArmMessage::getObjectNum,MessageDTO::setNumber))
			.addMappings(mapper->mapper.map(RoboticArmMessage::getMessageType,MessageDTO::setMsgType))
			.addMappings(mapper->mapper.map(RoboticArmMessage::getPickIndex,MessageDTO::setIndex))
			.addMappings(mapper->mapper.map(RoboticArmMessage::getMessageType,MessageDTO::setMessageType));
		modelMapper.typeMap(MessageDTO.class,RoboticArmMessage.class)
			.addMappings(mapper->mapper.map(MessageDTO::getUrl,RoboticArmMessage::setProcessedImgURL))
			.addMappings(mapper->mapper.map(MessageDTO::getNumber,RoboticArmMessage::setObjectNum))
			.addMappings(mapper->mapper.map(MessageDTO::getMsgType,RoboticArmMessage::setMessageType))
			.addMappings(mapper->mapper.map(MessageDTO::getIndex,RoboticArmMessage::setPickIndex))
			.addMappings(mapper->mapper.map(MessageDTO::getMessageType,RoboticArmMessage::setMessageType));
	}
}
