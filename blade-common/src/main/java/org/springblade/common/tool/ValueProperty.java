package org.springblade.common.tool;


import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Data
public class ValueProperty {

	@Value("${file_path.data_code_image_before}")
	private String dataCodeImageBefore;

	@Value("${file_path.data_code_image_after}")
	private String dataCodeImageAfter;

	@Value("${file_path.ocr_image_before}")
	private String ocrImageBefore;

	@Value("${file_path.ocr_image_after}")
	private String ocrImageAfter;

}
