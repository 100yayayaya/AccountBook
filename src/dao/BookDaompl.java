package dao;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import dto.BookDto;
import file.FileProc;
import single.Booksingle;

public class BookDaompl 
implements BookDao {
	
	//스캐너
	Scanner sc = new Scanner(System.in);
	
	//파일
	private FileProc fp;
	
	//리스트
	public BookDaompl() {
	
		fp = new FileProc("humans");
		load();	
	}
	
	
	
	@Override
	public void insert() {
		// TODO 인설트
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

	    try {
	        // 날짜
	    	System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
	        System.out.print("날짜는 6자리 숫자로 입력해주세요   ");
	        
	        String day = sc.next();
	        if(day.length() != 6 ) {
	        	System.out.println("ϵ( -᷅‎ ɞ -᷄ )϶ 6자리숫자요!\n");
	        	return;
	        }

	        // 수익/비용
	        System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
	        System.out.print("수익은 1번 & 비용은 2번 골라주세요    ");
	        int input = sc.nextInt();
	        boolean type = (input == 1);
	        if(input != 1 && input != 2) {
	        	System.out.println("(˙ỏ˙)!! 1 또는 2요\n");
	        	return;
	        }
	        

	        // 금액
	        System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
	        System.out.println("금액을 입력해주세요!");
	        int money = sc.nextInt();

	        // 방지턱
	        sc.nextLine();

	        // 거래명
	        System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
	        System.out.println("거래명을 입력하세요!");
	        String name = br.readLine();

	        // 메모
	        System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
	        System.out.println("메모를 입력하세요!");
	        String note = br.readLine();

	        // 저장
	        BookDto dto = new BookDto(day, name, type, money, note);

	        Booksingle s = Booksingle.getInstance();
	        s.list.add(dto);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	@Override
	public void dayselsct() {
		// TODO 날짜 검색
		
		//날짜입력
		System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
		System.out.println("  검색할 날짜를 입력해주세요");
		String day = sc.next();
		
		//날짜찾기
		List<BookDto> findday = new ArrayList<BookDto>();
		Booksingle s = Booksingle.getInstance();
		for (BookDto dayDto : s.list) {
			if(dayDto.getDay().contains(day)) {
				findday.add(dayDto);
			}
		}
		//똑바로 입력안할때 
		if(findday.isEmpty()) {
			System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
			System.out.println(" (º-°)..똑바로 입력해주세요!");
			return;
		}
		System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
		System.out.println("   검색한 날짜에 금액입니다!");
		for (BookDto Dto : findday) {
			System.out.println(Dto.toString());
		}
		
		
		
	}

	@Override
	public void titleselsct() {
		// TODO 거래명으로 찾긔
		
		//거래명 입력창
		System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
		System.out.println("   찾는 거래명을 입력하세요");
		String name = sc.next();
		
		//거래명 찾기함수
		List<BookDto> findname = new ArrayList<BookDto>();
		Booksingle n = Booksingle.getInstance();
		for(BookDto Dto : n.list) {
			if(Dto.getName().contains(name)) {
				findname.add(Dto);
			}
		}
		
		//잘못입력할때
		if(findname.isEmpty()) {
			System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
			System.out.println(" (ノдヽ)똑바로 입력하세요...");
			return;
		}
		System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
		System.out.println("     검색한 거래명입니다");
		for (BookDto Dto : findname) {
			System.out.println(Dto.toString());
			
		}
		
		
	}

	@Override
	public void monthlytotal() {
		// TODO 월별통계
		//입력받기
		System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
		System.out.println("검색할 날짜 숫자 4개를 입력해 주세요");
		String monthly = sc.next();
		if(monthly.length() != 4) {
			System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
			System.out.println("  (¯ᒡ¯)... 숫자 4개요");
		}
		
		//변수
		int plus = 0;
		int minus = 0;
		
		//날짜 추출하기
		for (BookDto dto : Booksingle.getInstance().list) {
			String yydd = dto.getDay().substring(0,4);
		//수익 비용
			if(yydd.equals(monthly)){
				if(dto.isType()) {
					plus += dto.getMoney();
				}else 
					minus += dto.getMoney();
			}
			
		}
		
		//결과~
		System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
		System.out.println(monthly + "통계는 ~? "+
						   " 수익 : " + plus + 
						   " 비용 : " + minus);
		
	}
	
	

	@Override
	public void yeartotal() {
		// TODO 기간별결산
		//입력
		System.out.println("기간별통계");
		String yymmdd = sc.next();
		
		//변수
		int plus = 0;
		int minus = 0;
		
		//날짜추출
		for (BookDto dto : Booksingle.getInstance().list) {
			String ymd = dto.getDay().substring(0,6);
		
		//금액추출
			if(ymd.equals(yymmdd)) {
				plus += dto.getMoney();
			}else 
				minus += dto.getMoney();
		}
		
		//결과
		System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
		System.out.println("이 기간의 통계는 ~ "
						   + yymmdd + " 수익 : " 
				           + plus + " 비용 : " 
						   + minus);
		
	}

	
	
	@Override
	public void save() {
		// TODO 저장
		fp.filesave();
	}

	@Override
	public void load() {
		// TODO 불러오기
		fp.fileLoad();
	}
	
	public void all() {
		// TODO 모두불러
		Booksingle s = Booksingle.getInstance();
		for (BookDto dto : s.list) {
			System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
			System.out.println(dto);
			System.out.println("❅*˚̩͙*‧₊̊‧*˚̩͙̩͙*‧₊̊‧*˚̩͙*‧₊̥‧*˚̩͙*‧₊̊‧₊‧*˚̩͙*‧₊̥❅");
		}
		
	}
	
	
	
}
