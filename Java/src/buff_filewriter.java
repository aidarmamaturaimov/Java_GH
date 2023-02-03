import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class buff_filewriter {

	public static void main(String[] args) {
		FileWriter writehandle = new FileWriter("\Users\aidarmamaturaimov\Desktop\ja.pages");
		BufferedWriter bw = new BufferedWriter(writehandle);
		bw.write("I writing you this email");
		bw.newline();
		bw.write("This is a fellow up email");
		bw.newLine();
		bw.write("This is the first session");
		bw.close();
		writehandle.closelose();
	}

}
