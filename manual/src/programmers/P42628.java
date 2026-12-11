package programmers;

import java.util.*;

// https://school.programmers.co.kr/learn/courses/30/lessons/42628
public class P42628 {
	public int[] solution(String[] operations) {
		Queue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());
		Queue<Integer> min = new PriorityQueue<>();

		for (String operation : operations) {
			StringTokenizer st = new StringTokenizer(operation);
			String cmd = st.nextToken();
			int num = Integer.parseInt(st.nextToken());

			if (cmd.equals("I")) {
				// 모든 큐에 모두 저장
				max.offer(num);
				min.offer(num);
			} else {
				if (max.isEmpty()) {	// 큐가 비어있으면 연산 무시
					continue;
				} else if (num == 1) {	// 최댓값 삭제
					min.remove(max.poll());
				} else if (num == -1) {	// 최솟값 삭제
					max.remove(min.poll());
				}
			}
		}

		if (!max.isEmpty()) {
			return new int[] { max.peek(), min.peek() };
		}

		return new int[] { 0, 0 };
	}
}
