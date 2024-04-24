import mvpapitool.MvpBcApi;
import resulttool.BcResult;
import toolinterface.ToolInterface;

public class demo {
	public static void main(String[] args) throws Exception {
//		MvpBcApi mvpBcApi = new MvpBcApi();
//		BcResult bcResult = mvpBcApi.mvpBcRead(System.getenv("MVP_HOME") + "\\Data\\img\\barcode.jpg");   //首先配置环境变量MVP_HOME,变量的值为 'mvplib' 的存放路径,使用System.getenv("MVP_HOME")获取值
//		ToolInterface.instance.mvpWriteImage("C:\\Users\\ZXF\\Desktop\\TEST\\5.jpg",bcResult.getImg());   //保存图片
		System.out.println(System.getenv("MVP_HOME"));
	}
}
