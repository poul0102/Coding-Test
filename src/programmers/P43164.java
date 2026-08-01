package programmers;

import java.util.*;

// https://school.programmers.co.kr/learn/courses/30/lessons/43164
public class P43164 {

	int n;
	boolean[] visited;
	String[][] tickets;
	List<String> answer = new ArrayList<>();

	public String[] solution(String[][] tickets) {
		n = tickets.length;
		visited = new boolean[n];
		this.tickets = tickets;

		// ICN에서 시작해 모든 티켓을 사용하는 경로 탐색
		dfs(0, "ICN", "ICN");

		// 알파벳 순으로 정렬
		Collections.sort(answer);

		return answer.get(0).split(" ");
	}

	void dfs(int count, String start, String route) {
		// 모든 티켓 사용 시 경로 저장
		if (count == n) {
			answer.add(route);
			return;
		}

		// 모든 티켓을 확인해 출발 가능한 티켓 조회
		for (int i = 0; i < n; i++) {
			// 아직 방문하지 않았고 현재 위치에서 출발 가능하다면
			if (!visited[i] && tickets[i][0].equals(start)) {
				visited[i] = true;
				dfs(count + 1, tickets[i][1], route + " " + tickets[i][1]);
				visited[i] = false; // 백트래킹
			}
		}
	}

}
