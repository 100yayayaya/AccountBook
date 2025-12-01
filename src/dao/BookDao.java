package dao;

public interface BookDao {
	
	
	void insert();
	// 가계부입력
	void dayselsct();
	// 날짜검색
	void titleselsct();
	// 제목검색
	void monthlytotal();
	// 월별결산
	void yeartotal();
	// 기간별결산
	
	void save();
	void load();
	void all();

}
