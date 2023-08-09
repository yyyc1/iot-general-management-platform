package org.springblade.iotdevice.constant;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DeviceMessageTypeHandler extends BaseTypeHandler<DeviceMessageTypeEnum> {
	@Override
	public void setNonNullParameter(PreparedStatement ps, int i, DeviceMessageTypeEnum parameter, JdbcType jdbcType) throws SQLException {
		ps.setInt(i,parameter.getValue());
	}

	@Override
	public DeviceMessageTypeEnum getNullableResult(ResultSet rs, String columnName) throws SQLException {
		String value = rs.getString(columnName);
		return value != null ? DeviceMessageTypeEnum.valueOf(value) : null;
	}

	@Override
	public DeviceMessageTypeEnum getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
		String value = rs.getString(columnIndex);
		return value != null ? DeviceMessageTypeEnum.valueOf(value) : null;
	}

	@Override
	public DeviceMessageTypeEnum getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
		String value = cs.getString(columnIndex);
		return value != null ? DeviceMessageTypeEnum.valueOf(value) : null;
	}
}
