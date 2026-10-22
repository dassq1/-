package henu.zhouliming_123456.demo1;

interface IChineseWelcome {
	//默认类型为 public static final
	String CHINESE_MSG = "你好，欢迎你！";
	//默认类型为public abstract
	void sayChinese();
}

interface IEnglishWelcome {
	public static final String ENGLISH_MSG = "Hello, Welcome!";
	public abstract void sayEnglish();
}

interface IWelcome extends IChineseWelcome, IEnglishWelcome{
	String ENGHLISH_AN_CHINESE_MSG = "Hello, Welcome!你好，欢迎你！";
	void sayChineseAndEnglish();
}