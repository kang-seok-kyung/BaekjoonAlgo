import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	static long[][] dist;
	static boolean[][] visited;
	static final long INF = Long.MAX_VALUE;
	
	public static void main(String[] args) throws IOException {
		BufferedReader bReader = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer sTokenizer = new StringTokenizer(bReader.readLine());
		int N = Integer.parseInt(sTokenizer.nextToken());
		int M = Integer.parseInt(sTokenizer.nextToken());
		int K = Integer.parseInt(sTokenizer.nextToken());
		
		List<Edge>[] graph = new ArrayList[N + 1];
		
		for (int i = 1; i <= N; i++) {
			graph[i] = new ArrayList<>();
		}
		
		for (int i = 0; i < M; i++) {
			sTokenizer = new StringTokenizer(bReader.readLine());
			int v1 = Integer.parseInt(sTokenizer.nextToken());
			int v2 = Integer.parseInt(sTokenizer.nextToken());
			int cost = Integer.parseInt(sTokenizer.nextToken());
			graph[v1].add(new Edge(v2, cost));
			graph[v2].add(new Edge(v1, cost));
		}
		
		dist = new long[K + 1][N + 1];
		visited = new boolean[K + 1][N + 1];
		
		for (int i = 0; i <= K; i++) {
			for (int j = 1; j <= N; j++) {
				dist[i][j] = INF;
			}
		}
		
		PriorityQueue<Edge> pq = new PriorityQueue<>();
		pq.offer(new Edge(1, 0, 0));
		dist[0][1] = 0;
		
		while (!pq.isEmpty()) {
			Edge cur = pq.poll();
			int curV = cur.v;
			long curCost = cur.cost;
			int curK = cur.k;
			
			if (visited[curK][curV]) continue;
			
			visited[curK][curV] = true;
			
			if (curV == N) break;
			
			for (Edge next : graph[curV]) {
				int nextV = next.v;
				long nextCost = next.cost;
				
				if (dist[curK][nextV] > curCost + nextCost) {
					pq.offer(new Edge(nextV, curCost + nextCost, curK));
					dist[curK][nextV] = curCost + nextCost;
				}
				
				if (curK < K && dist[curK + 1][nextV] > curCost) {
					pq.offer(new Edge(nextV, curCost, curK + 1));
					dist[curK + 1][nextV] = curCost;
				}
			}
		}
		
		long min = INF;
		for (int i = 0; i <= K; i++) {
			if (min > dist[i][N]) {
				min = dist[i][N];
			}
		}
		System.out.println(min);
	}
}

class Edge implements Comparable<Edge> {
	int v;
	long cost;
	int k;
	
	public Edge(int v, long cost, int k) {
		this.v = v;
		this.cost = cost;
		this.k = k;
	}
	
	public Edge(int v, long cost) {
		this.v = v;
		this.cost = cost;
	}

	@Override
	public int compareTo(Edge o) {
		return Long.compare(this.cost, o.cost);
	}
}