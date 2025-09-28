import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Arrays;

public class Polynomial{

	double [] nonzeroCoefficients;
	int [] exponents;
	
	public Polynomial(){
		nonzeroCoefficients = new double[0];
		exponents = new int[0];
	}
	
	public Polynomial(double[] coeff, int[] exp){
		nonzeroCoefficients = new double[coeff.length];
		exponents = new int[exp.length];
		for (int i=0; i<coeff.length; i++){
			nonzeroCoefficients[i] = coeff[i];
		}
		for (int i=0; i<exp.length; i++){
			exponents[i] = exp[i];
		}
		
	}
	

	public Polynomial(File file) throws IOException {
		BufferedReader input = new BufferedReader(new FileReader(file));
		String line = input.readLine();
		String [] terms = line.split("(?=[+-])");
		nonzeroCoefficients = new double[terms.length];
		exponents = new int[terms.length];
		int size = 0;

		for (String term : terms){
			double coeff;
			int exp;
			if (term.contains("x")){
				String stringCoeff = term.substring(0, term.indexOf("x"));
				String stringExp = term.substring(term.indexOf("x")+1);
				if (stringCoeff.equals("")){
					coeff = 1;
				} else if(stringCoeff.equals("-")){
					coeff = -1;
				} else {
					coeff = Double.parseDouble(stringCoeff);
				}
				if (stringExp.equals("")){
					exp = 1;
				} else {
					exp = Integer.parseInt(stringExp);
				}
			} else {
				coeff = Double.parseDouble(term);
				exp = 0;
			}
			nonzeroCoefficients[size] = coeff;
			exponents[size] = exp;
			size++;
		}
		
		input.close();
	}

	public void saveToFile(String fileName) throws IOException {

		String polynomial = "";
		FileWriter output = new FileWriter(fileName, false);	
		
		for (int i=0; i<exponents.length; i++){
			String coeff = String.valueOf(nonzeroCoefficients[i]);
			String exp = String.valueOf(exponents[i]);
			
			if ( i>0 && nonzeroCoefficients[i] >0){
				coeff = "+" + coeff;
			}
			
			if (exp.equals("0")){
				polynomial += coeff;
			} else if (exp.equals("1")){
				polynomial += coeff + "x";
			} else {
				polynomial += coeff + "x" + exp;
			}
		}

		output.write(polynomial);
		output.close();
	}

	public Polynomial add(Polynomial poly){
		
		int maxLength = this.exponents.length + poly.exponents.length;
		double [] tempCoeffs = new double[maxLength];
		int [] tempExp = new int[maxLength];
		
		int size = 0;

		for (int i=0; i<this.exponents.length; i++){
			tempCoeffs[size] = this.nonzeroCoefficients[i];
			tempExp[size] = this.exponents[i];
			size++;
	
		}
		
		
		for (int i=0; i<poly.exponents.length; i++){
			int exp = poly.exponents[i];
			double coeff = poly.nonzeroCoefficients[i];
			boolean found = false;

			for (int j=0; j<size; j++){
				if (tempExp[j] == exp){
					tempCoeffs[j] += coeff;
					found = true;
					break;
				}
			}
			if (found == false){
				tempExp[size] = exp;
				tempCoeffs[size] = coeff;
				size++;
			}
		}

		int nonzeroCount =0;
		for (int i=0;i<size; i++){
			if (tempCoeffs[i] != 0 ){
				nonzeroCount++;
			}
		}
		double [] resultCoeffs = new double[nonzeroCount];
		int[] resultExp = new int[nonzeroCount];
		int idx =0;
		for (int i=0; i< size; i++){
			if (tempCoeffs[i] != 0){
				resultCoeffs[idx] = tempCoeffs[i];
				resultExp[idx] = tempExp[i];
				idx++;
			}
		}

		return new Polynomial(resultCoeffs, resultExp);
	}
	
	public double evaluate(double value){
		double result = 0;
		for (int i=0; i<nonzeroCoefficients.length; i++){
			result += nonzeroCoefficients[i]*(Math.pow(value,exponents[i]));
		
		}
		return result;
	}

	public boolean hasRoot(double value){
		 return evaluate(value) == 0;
	}

	public Polynomial multiply(Polynomial poly){
		int maxLength = this.exponents.length*poly.exponents.length;
		double [] tempCoeffs = new double [this.exponents.length*poly.exponents.length];
		int [] tempExp = new int [this.exponents.length*poly.exponents.length];

		int size = 0;
		
		for (int i=0; i<this.exponents.length;i++){
			for (int j=0; j<poly.exponents.length;j++){
				double coeff = this.nonzeroCoefficients[i] * poly.nonzeroCoefficients[j];
				int exp = this.exponents[i] + poly.exponents[j];
				boolean found=false;
				for (int z=0; z<size;z++){
					if (tempExp[z] == exp){
						tempCoeffs[z] += coeff;
						found = true;
						break;
					}
				}
				if (found==false){
					tempCoeffs[size] = coeff;
					tempExp[size] = exp;
					size++;
				}
			}
		}

		int nonzeroCount =0;
		for (int i=0;i<size; i++){
			if (tempCoeffs[i] != 0 ){
				nonzeroCount++;
			}
		}
		double [] resultCoeffs = new double[nonzeroCount];
		int[] resultExp = new int[nonzeroCount];
		int idx =0;
		for (int i=0; i<size; i++){
			if (tempCoeffs[i] != 0){
				resultCoeffs[idx] = tempCoeffs[i];
				resultExp[idx] = tempExp[i];
				idx++;
			}
		}

		return new Polynomial(resultCoeffs, resultExp);
	}


}