package org.springblade.iotrecognition.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springblade.iotrecognition.entity.Picture;
import org.springblade.iotrecognition.mapper.PicMapper;
import org.springblade.iotrecognition.service.IPicService;
import org.springframework.stereotype.Service;

@Service
public class PicServiceImpl extends ServiceImpl<PicMapper, Picture> implements IPicService {

}
