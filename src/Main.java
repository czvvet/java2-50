
public class Main {

	public static void main(String[] args) {
		
		Animal a1 = new Dog();
		Animal a2 = new Cat();
		
		Dog dog = (Dog) a1;
		dog.speak();
		
		Cat cat = (Cat) a2;
		cat.speak();

	}

}
