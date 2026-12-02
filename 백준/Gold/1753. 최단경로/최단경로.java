import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	static final int INF = Integer.MAX_VALUE;
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		StringBuilder sb = new StringBuilder();
		
		int V = Integer.parseInt(st.nextToken());
		int E = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(br.readLine());
		List<Node>[] graph = new ArrayList[V + 1];
		
		for (int i = 1; i <= V; i++) {
			graph[i] = new ArrayList<>();
		}
		
		for (int i = 0; i < E; i++) {
			st = new StringTokenizer(br.readLine());
			int u = Integer.parseInt(st.nextToken());
			int v = Integer.parseInt(st.nextToken());
			int w = Integer.parseInt(st.nextToken());
			graph[u].add(new Node(v, w));
		}
		
		PriorityQueue<Node> pq = new PriorityQueue<>();
		int[] dist = new int[V + 1];
		
		for (int i = 1; i <= V; i++) {
			dist[i] = INF;
		}
		
		dist[K] = 0;
		pq.offer(new Node(K, 0));

		while (!pq.isEmpty()) {
			Node cur = pq.poll();
			int curV = cur.v;
			int curW = cur.w;
			
			for (Node next : graph[curV]) {
				int nextV = next.v;
				if (curW + next.w < dist[nextV]) {
					dist[nextV] = curW + next.w;
					pq.offer(new Node(nextV, dist[nextV]));
				}
			}
		}
		
		for (int i = 1; i <= V; i++) {
			if (dist[i] == INF) {
				sb.append("INF");
			} else {
				sb.append(dist[i]);
			}
			sb.append("\n");
		}
		System.out.println(sb);
	}
}

class Node implements Comparable<Node>{
	int v;
	int w;
	
	public Node(int v, int w) {
		this.v = v;
		this.w = w;
	}

	@Override
	public int compareTo(Node o) {
		return Integer.compare(this.w, o.w);
	}
}