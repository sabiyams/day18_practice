package com.polymor_inheritance;
import java.util.Scanner;
class Animal {
	//method
	public void makeSound() {}
		
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("First line:");
		int N=sc.nextInt();
		sc.nextLine();
		for(int i=0;i<N;i++) {
			String animaltype=sc.nextLine();
			Animal animal;
			if(animaltype.equals("Dog")) {
				animal=new Dog();
			}else if(animaltype.equals("Cat")) {
				animal=new Cat();
			}else if(animaltype.equals("Cow")) {
				animal=new Cow();
			}else {
				System.out.println("invalid");
				continue;
			}
			animal.makeSound();
		}
		sc.close();
	}
}
