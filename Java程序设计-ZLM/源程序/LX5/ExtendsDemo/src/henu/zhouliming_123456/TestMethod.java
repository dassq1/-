package henu.zhouliming_123456;

public class TestMethod {

	/** 
	 *  1、引用变量的编译时的类型是Animal，运行时类型是Dog，
	 *  当运行时调用该引用变量的方法时，其方法行为总是表现出子类方法的行为特征，
	 *  而不是父类方法的行为特征。
	 *  2、引用变量只能调用声明该变量时所用类里包含的方法，Animal animal
	 *  3、Object p = new Person(); 代码定义一个变量p，则这个p只能调用
	 *  Object类的方法，而不能调用Person类里定义的方法。
	 *  
	 *  得：上转型对象可以操作和使用子类继承或者重写的方法。
	 *  失：上转型对象丧失了对子类新增成员变量或新增的方法的操作和使用。
	 */
	public static void main(String[] args) {
		Animal animal_1 = new Dog();   // 向上转型
		Animal animal_2 = new Cat();
		Dog dog = (Dog) animal_1;    //向下转型
		
		animal_1.voice();
		animal_1.selfAnimal();
		System.out.println(animal_1.name);
		
		System.out.println("----------------------");
		
		dog.voice();
		dog.selfAnimal();
		dog.selfDog();
		System.out.println(dog.name);
		
		System.out.println("----------------------");
		
		whichAnimalVoice(animal_1);
		whichAnimalVoice(animal_2);
	}
	
	public static void whichAnimalVoice(Animal a){
		a.voice();
	}
	
}
