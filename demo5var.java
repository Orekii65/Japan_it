public class demo2var{
	public static void main(String[] args){
		int j=(int)10000000000L;
		System.out.println(j);//数据溢出
		byte b=10;
		System.out.println(b);
		//会自动把byte提升为int如果没有超出范围jvm自动 转换类型
		b=(byte)(b+1);//当右边有变量时需要自己强转
		System.out.println(b);
		char c='中';
		System.out.println(c+0);
		//会去ASCII表中找或万国表
	}
}