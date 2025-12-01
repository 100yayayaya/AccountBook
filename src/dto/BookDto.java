package dto;

public class BookDto {
	
	//날짜
	private String day;
	//거래명
	private String name;
	//수익&비용
	private boolean type;
	//거래금액
	private int money;
	//메모
	private String note;
	
	
	public BookDto() {
		
	}
	

	public BookDto(String day, String name, boolean type, int money, String note) {
		super();
		this.day = day;
		this.name = name;
		this.type = type;
		this.money = money;
		this.note = note;
	}


	public String getDay() {
		return day;
	}


	public void setDay(String day) {
		this.day = day;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public boolean isType() {
		return type;
	}


	public void setType(boolean type) {
		this.type = type;
	}


	public int getMoney() {
		return money;
	}


	public void setMoney(int money) {
		this.money = money;
	}


	public String getNote() {
		return note;
	}


	public void setNote(String note) {
		this.note = note;
	}


	@Override
	public String toString() {
		return "BookDto [day=" + day + ", name=" + name + ", type=" + type + ", money=" + money + ", note=" + note
				+ "]";
	}
	
	public String getData() {
	    String typeStr = type ? "1" : "2"; 
	    return day + "-" + name + "-" + typeStr + "-" + money + "-" + note;
	}
	



}
