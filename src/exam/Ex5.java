package exam;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Ex5 {
	
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
			
			//패스워드 - 대문자 + 소문자 + 숫자 + 특수문자(!@#$%^*+=-)를 각각 한 개 이상씩 포함한 4~16자리
			String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[!@#$%^*+=-]).{4,20}$";
	
			System.out.println("** 비밀번호형식(영문대/소문자,숫자,특수문자를 각각 한개 이상포함하여 4~16자 이내)");
			while(true) {
				System.out.print("** 비밀번호를 입력하세요 ==> ");
				String pwd = sc.next();
				if(!Pattern.matches(regex, pwd)) {
					System.out.println("비밀번호형식에 맞도록 입력해 주세요.");
					continue;
				}
				System.out.print("통과 되었습니다. 다시 또 비밀번호 작업을 계속할까요?(y/n) ");
				String yn = sc.next().toUpperCase();
				if(yn.equals("N")) break;
				System.out.println();
			}
			System.out.println("수고하셨습니다............");
			
			sc.close();
			Scanner sc1 = new Scanner(System.in);
			
			//패스워드 - 대문자 + 소문자 + 숫자 + 특수문자(!@#$%^*+=-)를 각각 한 개 이상씩 포함한 4~16자리
			String regex1 = "";
	
			System.out.println("** 비밀번호형식(영문대/소문자,숫자,특수문자를 각각 한개 이상포함하여 4~16자 이내)");
			while(true) {
				System.out.print("** 비밀번호를 입력하세요 ==> ");
				String pwd = sc1.next();
				if(!Pattern.matches(regex1, pwd)) {
					System.out.println("비밀번호형식에 맞도록 입력해 주세요.");
					continue;
				}
				System.out.print("통과 되었습니다. 다시 또 비밀번호 작업을 계속할까요?(y/n) ");
				String yn = sc1.next().toUpperCase();
				if(yn.equals("N")) break;
				System.out.println();
			}
			System.out.println("수고하셨습니다............");
			
			sc1.close();
}
}
