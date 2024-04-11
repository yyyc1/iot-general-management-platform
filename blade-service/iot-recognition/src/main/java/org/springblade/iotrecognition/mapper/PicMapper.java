package org.springblade.iotrecognition.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springblade.iotrecognition.entity.Picture;

@Mapper
public interface PicMapper extends BaseMapper<Picture> {
}
