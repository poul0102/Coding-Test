package programmers;

import java.util.*;

// https://school.programmers.co.kr/learn/courses/30/lessons/131704
public class P131704 {
	public int solution(int[] order) {
		int answer = 0;

		// 보조 컨테이너 벨트
		Stack<Integer> sub = new Stack<>();

		// 기사가 원하는 상자의 위치
		int idx = 0;

		for (int i = 0; i < order.length; i++) {
			// 보조 컨테이너 벨트에 보관
			sub.push(i + 1);

			// 보조 컨테이너 벨트의 상자 꺼내기
			while (!sub.isEmpty()) {
				if (order[idx] == sub.peek()) {
					sub.pop();
					answer++;
					idx++;
				} else {
					break;
				}
			}
		}

		return answer;
	}
}
