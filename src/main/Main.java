package main;

import java.util.Scanner;

import dao.BookDao;
import dao.BookDaompl;

public class Main {

	public static void main(String[] args) {
		
		//menu
		Scanner sc = new Scanner(System.in);
		BookDao dao = new BookDaompl();
		Boolean out = false;
		
		while(true) {
			System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
			System.out.println("       ☜ ♬가계부♪ ☞");
			System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
			System.out.println("     1. 입출금 입력하기");
			System.out.println("     2. 가계부 날짜검색");
			System.out.println("     3. 가계부 거래명검색");
			System.out.println("     4. 가계부 월별통계");
			System.out.println("     5. 가계부 기간검색");
			System.out.println("     6. 가계부 저   장");
			System.out.println("     7. 가계부 히스토리");
			System.out.println("     8.   종    료");
			System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
			//입력
			System.out.print(" 번호를 선택해주세요(∩｀-´)⊃━☆   ");
//			System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
			int number = sc.nextInt();
			
			//조건분기
			switch(number) {
			case 1 :
				dao.insert();
				break;
				
			case 2 :
				dao.dayselsct();
				break;
				
			case 3 :
				dao.titleselsct();
				break;
			
			case 4 :
				dao.monthlytotal();
				break;
			
			case 5 :
				dao.yeartotal();
				break;
			
			case 6 :
				dao.save();
				break;
			
			case 7 :
				dao.all();
				break;
				
			case 8 :
				out = true;
				break;
	
	
			}
			if(out) {
				System.out.println("프로그램 종료");
				break;
			}
		}
	}
}
