import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
	static List<Edge> edgeLists = new ArrayList<>();
	static int N;
	static long minCost;
	static int[] parent;
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		N = Integer.parseInt(br.readLine());
		int[][] pointLists = new int[N][4];
		
		// 0번 인덱스는 노드 번호
		// (노드번호, x, y, z)
		for (int i = 0; i < N; i++) {
			pointLists[i][0] = i;
			st = new StringTokenizer(br.readLine());
			pointLists[i][1] = Integer.parseInt(st.nextToken());
			pointLists[i][2] = Integer.parseInt(st.nextToken());
			pointLists[i][3] = Integer.parseInt(st.nextToken());
		}
		
		Arrays.sort(pointLists, (o1, o2) -> Integer.compare(o1[1], o2[1]));
		addEdge(pointLists, 1);
		
		Arrays.sort(pointLists, (o1, o2) -> Integer.compare(o1[2], o2[2]));
		addEdge(pointLists, 2);
		
		Arrays.sort(pointLists, (o1, o2) -> Integer.compare(o1[3], o2[3]));
		addEdge(pointLists, 3);
		
		Collections.sort(edgeLists);
		
		parent= new int[N];
		for (int i = 0; i < N; i++) {
			parent[i] = i;
		}
		
		int cnt = 0;
		for (Edge edge : edgeLists) {
			if (cnt == N - 1) break;
			
			if (union(edge)) cnt++;
		}
		
		System.out.println(minCost);
	}
	
	static void addEdge(int[][] pointLists, int col) {
		int prevCnt = 0;
		int cnt = 0;
		int prevNum = Integer.MAX_VALUE;
		for (int i = 0; i <= N; i++) {
			int curNum = i == N ? Integer.MAX_VALUE : pointLists[i][col];

			if (curNum == prevNum) {
				for (int j = i - cnt; j < i; j++) {
			        edgeLists.add(new Edge(pointLists[j][0], pointLists[i][0], 0));
			    }
				cnt++;
			} else {
				for (int j = 0; j < prevCnt; j++) {
					for (int k = 0; k < cnt; k++) {
						int index1 = i - cnt - prevCnt + j;
						int index2 = i - cnt + k;
						edgeLists.add(new Edge(pointLists[index1][0], pointLists[index2][0], 
								Math.abs(pointLists[index1][col] - pointLists[index2][col])));
					}
				}
				prevCnt = cnt;
				cnt = 1;
				prevNum = curNum;
			}
		}
	}
	
	static boolean union(Edge cur) {
		int p1 = find(cur.v1);
		int p2 = find(cur.v2);
		
		if (p1 == p2) return false;
		
		parent[p2] = p1;
		minCost += cur.cost;
		return true;
	}
	
	static int find(int v) {
		if (parent[v] == v) return v;
		
		return parent[v] = find(parent[v]);
	}
}

class Edge implements Comparable<Edge>{
	int v1;
	int v2;
	int cost;
	
	public Edge(int v1, int v2, int cost) {
		this.v1 = v1;
		this.v2 = v2;
		this.cost = cost;
	}

	@Override
	public int compareTo(Edge o) {
		return Integer.compare(this.cost, o.cost);
	}
}