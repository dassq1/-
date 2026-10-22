package henu.zhouliming_123456.demo2;

public class TestCallBack {

	public static void main(String[] args) {
		UseDriver ud = new UseDriver() ;
        DBdriver ibm = new IBMdriver() ;  // 上转型
        ud.useDriver(ibm) ;
	}
}

//sun公司定义的接口
interface DBdriver{
     void connect() ; 
}

//实现者
class IBMdriver implements DBdriver{
    public void connect(){
        System.out.println("IBM Connect") ; 
    }
}

//使用者
class UseDriver{
    public void useDriver(DBdriver db){  //接口变量作为该类方法的参数
        db.connect();                    //方法中的参数 调用接口中的方法
    } 
}

