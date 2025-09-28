import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Arrays;

public class Driver {
	public static void main(String [] args) throws IOException {
		Polynomial p = new Polynomial();
		System.out.println("p.evaluate(3) = " + p.evaluate(3) + " (answer: 0)");
		
		double [] c1 = {6,-2,5};
		int [] e1 = {0,1,3};
		Polynomial p1 = new Polynomial(c1, e1);
		System.out.println("p1(1) = " + p1.evaluate(1) + " (answer: 9)");
		System.out.println("p1.hasRoot(1)? : " + p1.hasRoot(1) + " answer: false");

		double [] c2 = {-2,-9};
		int [] e2 = {1, 4};
		Polynomial p2 = new Polynomial(c2, e2);
		Polynomial sum = p1.add(p2);
		System.out.println("p1+p2 coefficients: " + Arrays.toString(sum.nonzeroCoefficients));
		System.out.println("p1+p2 exponents: " + Arrays.toString(sum.exponents));
		System.out.println("sum(0.1) = " + sum.evaluate(0.1) +" (answer: 5.6041)");
		
		if(sum.hasRoot(1))
			System.out.println("1 is a root of sum");
		else
			System.out.println("1 is not a root of sum");

		Polynomial product = p1.multiply(p2);
		System.out.println("p1*p2 coefficients: " + Arrays.toString(product.nonzeroCoefficients));
		System.out.println("p1*p2 exponents: " + Arrays.toString(product.exponents));
		System.out.println("p1*p2(0) = " + product.evaluate(0) +" (answer: 0)");
		System.out.println("p1*p2(-3) = " + product.evaluate(-3) +" (answer: 88292)");

		File file = new File("poly.txt");
		p1.saveToFile("poly.txt");

		Polynomial p3 = new Polynomial(file);
		System.out.println("p3(1) = " + p3.evaluate(1) + " answer: 9 ");
		
	}
}