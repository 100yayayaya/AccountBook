package single;

import java.util.ArrayList;
import java.util.List;

import dto.BookDto;

public class Booksingle {
	
	private static Booksingle sc = null;
	public List<BookDto> list = null;
	
	private Booksingle() {
		list = new ArrayList<BookDto>();
		
	}
	
	public static Booksingle getInstance() {
		if(sc == null) {
			sc = new Booksingle();
		}
		return sc;
	}
	

}
