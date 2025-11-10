package dog;
class Dog {
	String name;
	int age = 0;
	double weight = 1.0d;

	Dog(String name) {
		this.name = name;
		age = 0;
		weight = 1.0d;
		System.out.println("子犬が誕生しました!");
	}

	public String getName() { 
		 return name; 
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (age < 0) {
			System.out.println("年齢を 0 未満にはできません。");
		} else {
			this.age = age;
		}
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		if (weight < 1.0 || weight > 100.0) {
			System.out.println("不正な体重設定です。体重の変更は行われませんでした");
		} else {
			this.weight = weight;
		}
	}

	public void showStates() {
		System.out.println("名前:" + name);
		System.out.println("年齢:" + age);
		System.out.println("体重:" + weight);
		System.out.println();
	}
}

public class Main {
	public static void main(String[] args) {
		// Dog インスタンスを生成 
		Dog dog = new Dog("pochi");
		dog.showStates();
		dog.weight -= 1.5d;
		dog.showStates();
	}
}