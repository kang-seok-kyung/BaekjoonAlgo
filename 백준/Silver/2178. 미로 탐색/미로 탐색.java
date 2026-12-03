import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	static int[] dr = {-1, 1, 0, 0};
	static int[] dc = {0, 0, -1, 1};
	
	public static void main(String[] args) throws IOException {
		BufferedReader bReader = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer sTokenizer = new StringTokenizer(bReader.readLine());
		int N = Integer.parseInt(sTokenizer.nextToken()); 
		int M = Integer.parseInt(sTokenizer.nextToken()); 
		char[][] map = new char[N][];
		boolean[][] visited = new boolean[N][M];
		
		for (int i = 0; i < N; i++) {
			map[i] = bReader.readLine().toCharArray();
		}
		
		Queue<Point> queue = new ArrayDeque<>();
		queue.offer(new Point(0, 0));
		visited[0][0] = true;
		
		int depth = 0;
		EXIT:while (!queue.isEmpty()) {
			int size = queue.size();
			depth++;
			
			for (int i = 0; i < size; i++) {
				Point cur = queue.poll();
				int curR = cur.r;
				int curC = cur.c;
				
				if (curR == N - 1 && curC == M - 1) {
					break EXIT;
				}
				
				for (int j = 0; j < 4; j++) {
					int nextR = curR + dr[j];
					int nextC = curC + dc[j];
					
					if (nextR < 0 || nextR >= N || nextC < 0 || nextC >= M) continue;
					
					if (!visited[nextR][nextC] && map[nextR][nextC] == '1') {
						queue.offer(new Point(nextR, nextC));
						visited[nextR][nextC] = true;
					}
				}
			}
		}
		
		System.out.println(depth);
	}
}

class Point {
	int r;
	int c;
	
	public Point(int r, int c) {
		this.r = r;
		this.c = c;
	}
}