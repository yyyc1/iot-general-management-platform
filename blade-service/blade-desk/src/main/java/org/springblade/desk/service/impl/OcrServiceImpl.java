package org.springblade.desk.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springblade.desk.entity.Ocr;
import org.springblade.desk.mapper.OcrMapper;
import org.springblade.desk.service.IOcrService;
import org.springframework.stereotype.Service;

@Service
public class OcrServiceImpl extends ServiceImpl<OcrMapper, Ocr> implements IOcrService {
}
