package file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import dto.BookDto;
import single.Booksingle;

public class FileProc {
	
	private File file;

	public FileProc(String filename) {
		file = new File("c:/tmp/" + filename + ".txt");
		createNewFile();
	}

	private void createNewFile() {
		try {
			if(file.createNewFile()) {
				System.out.println("파일이 성공적으로 생성되었습니다.");
			}else {
				System.out.println("같은 이름의 파일이 존재합니다.");
			}
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	public void filesave() {
		try {
			PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(file)));
			
			Booksingle s = Booksingle.getInstance();
			for(BookDto dto : s.list) {
				pw.println(dto.getData());
			}
			pw.close();
		}catch(IOException e) {
			e.printStackTrace();
		}
		System.out.println("저장완료했습니다.");
	}
	
	public void fileLoad() {
		try {
		BufferedReader br = new BufferedReader(new FileReader(file));
		
		String str = "";
		Booksingle s = Booksingle.getInstance();
		while((str = br.readLine()) != null){
			String data[] = str.split("-");
			boolean type = data[2].equals("1");
			BookDto dto = new BookDto(data[0], data[1], type, Integer.parseInt(data[3]), data[4]);
			s.list.add(dto);
		}
		br.close();
		} catch (FileNotFoundException e) {			
			e.printStackTrace();
		} catch (IOException e) {			
			e.printStackTrace();
		}
	}	
}
