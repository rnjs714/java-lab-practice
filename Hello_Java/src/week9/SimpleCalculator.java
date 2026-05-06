package week9;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SimpleCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try {
			int op1, op2, result;
			String line = br.readLine();
			String[] token_add = line.split("\\+");
			String[] token_sub = line.split("\\-");
			if(token_add.length == 2) {
				op1 = Integer.valueOf(token_add[0]);
				op2 = Integer.valueOf(token_add[1]);
				if(op1 == 0 || op2 == 0) throw new AddZeroException();
				if(op1 < 0 || op1 > 1000) throw new OutOfRangeException();
				result = op1+op2;
				if(result < 0 || result > 1000) throw new OutOfRangeException();
				System.out.println(result);
			}
			else {
				op1 = Integer.valueOf(token_sub[0]);
				op2 = Integer.valueOf(token_sub[1]);
				if(op1 == 0 || op2 == 0) throw new SubtractZeroException();
				if(op1 < 0 || op1 > 1000) throw new OutOfRangeException();
				result = op1-op2;
				if(result < 0 || result > 1000) throw new OutOfRangeException();
				System.out.println(result);
			}
			
		} catch(IOException e){
			System.out.println("IOException");
		} catch(AddZeroException e) {
			System.out.println("AddZeroException");
		} catch(SubtractZeroException e) {
			System.out.println("SubtractZeroException");
		} catch(OutOfRangeException e) {
			System.out.println("OutOfRangeException");
		}
		
		
	}
	
	public static class OutOfRangeException extends Exception {
		private static final long serialVersionUID = 1L;
	}
	
	public static class AddZeroException extends Exception {
		private static final long serialVersionUID = 1L;
	}
	
	public static class SubtractZeroException extends Exception {
		private static final long serialVersionUID = 1L;
	}

}
