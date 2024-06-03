package org.springblade.desk.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springblade.core.mp.base.BaseServiceImpl;
import org.springblade.desk.entity.DataCode;
import org.springblade.desk.mapper.DataCodeMapper;

import org.springblade.desk.service.IDataCodeService;
import org.springframework.stereotype.Service;

@Service
public class DataCodeServiceImpl extends ServiceImpl<DataCodeMapper, DataCode> implements IDataCodeService {
}
