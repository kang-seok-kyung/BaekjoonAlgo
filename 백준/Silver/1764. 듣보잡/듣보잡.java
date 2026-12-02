import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader bReader = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer sTokenizer = new StringTokenizer(bReader.readLine());
		StringBuilder sBuilder = new StringBuilder();
		int N = Integer.parseInt(sTokenizer.nextToken());
		int M = Integer.parseInt(sTokenizer.nextToken());
		int size = N + M;
		String[] personLists = new String[size];
		
		for (int i = 0; i < size; i++) {
			personLists[i] = bReader.readLine();
		}
		
		Arrays.sort(personLists);
		
		int cnt = 0;
		for (int i = 0; i < size - 1; i++) {
			if (personLists[i].equals(personLists[i + 1])) {
				cnt++;
				sBuilder.append(personLists[i]).append("\n");
			}
		}
		
		System.out.println(cnt);
		System.out.println(sBuilder);
	}
}