import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	static char[][] map;
	static boolean[][][] visited;
	static int[] dr = {-1, 1, 0, 0};
	static int[] dc = {0, 0, -1, 1};
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		map = new char[N][];
		visited = new boolean[2][N][M];
		
		for (int i = 0; i < N; i++) {
			map[i] = br.readLine().toCharArray();
		}
		
		Queue<Point> q = new ArrayDeque<>();
		q.offer(new Point(0, 0, 0));
		visited[0][0][0] = true;
		
		int depth = 0;
		while (!q.isEmpty()) {
			int size = q.size();
			depth++;
			
			// 깊이 단위로 큐에서 꺼냄
			for (int i = 0; i < size; i++) {
				Point cur = q.poll();
				int curR = cur.r;
				int curC = cur.c;
				int curBroke = cur.broke;
				
				if (curR == N - 1 && curC == M - 1) {
					System.out.println(depth);
					return;
				}
			
				for (int j = 0; j < 4; j++) {
					int nextR = curR + dr[j];
					int nextC = curC + dc[j];
					
					if (nextR < 0 || nextR >= N || nextC < 0 || nextC >= M) continue;
					
					if (visited[curBroke][nextR][nextC] ) {
						continue;
					} else if (map[nextR][nextC] == '0') {
						q.offer(new Point(nextR, nextC, curBroke));
						visited[curBroke][nextR][nextC] = true;
					} else if (curBroke == 0) {
						q.offer(new Point(nextR, nextC, 1));
						visited[1][nextR][nextC] = true;
					}
				}
			}
		}
		System.out.println(-1);
	}
}

class Point {
	int r;
	int c;
	int broke;
	
	public Point(int r, int c, int broke) {
		this.r = r;
		this.c = c;
		this.broke = broke;
	}
}