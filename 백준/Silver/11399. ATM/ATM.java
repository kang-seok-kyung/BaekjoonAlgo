import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	
	public static void main(String[] args) throws IOException {
		BufferedReader bReader = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer sTokenizer;
		int N = Integer.parseInt(bReader.readLine());
		int[] timeLists = new int[N];
		
		sTokenizer = new StringTokenizer(bReader.readLine());
		for (int i = 0; i < N; i++) {
			timeLists[i] = Integer.parseInt(sTokenizer.nextToken());
		}
		
		Arrays.sort(timeLists);
		
		int result = 0;
		for (int i = 0; i < N; i++) {
			result += timeLists[i] * (N - i);
		}
		
		System.out.println(result);
	}
}