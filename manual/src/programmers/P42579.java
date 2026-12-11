package programmers;

import java.util.*;

// https://school.programmers.co.kr/learn/courses/30/lessons/42579
public class P42579 {
	public int[] solution(String[] genres, int[] plays) {
		List<Integer> answer = new ArrayList<>();
		Map<String, Integer> total = new HashMap<>(); // 장르별 전체 재생 횟수

		Map<String, List<int[]>> genreSongs = new HashMap<>(); // 장르별 각 재생 횟수

		for (int i = 0; i < genres.length; i++) {
			total.put(genres[i], total.getOrDefault(genres[i], 0) + plays[i]);

			if (!genreSongs.containsKey(genres[i])) {
				genreSongs.put(genres[i], new ArrayList<>());
			}

			genreSongs.get(genres[i]).add(new int[] { i, plays[i] });
		}

		// 재생 횟수를 기준으로 장르 정렬
		List<String> sorted = new ArrayList<>(total.keySet());
		sorted.sort((a, b) -> total.get(b) - total.get(a));

		for (String genre : sorted) {
			List<int[]> songs = genreSongs.get(genre); // 고유 번호와 재생 횟수

			// 많이 재생된 노래 먼저 수록, 재생 횟수가 같으면 고유 번호가 낮은 노래 먼저 수록
			songs.sort((a, b) -> {
				if (b[1] != a[1])
					return b[1] - a[1];
				return a[0] - b[0];
			});

			answer.add(songs.get(0)[0]);
			if (songs.size() > 1) {
				answer.add(songs.get(1)[0]);
			}
		}

		return answer.stream().mapToInt(i -> i).toArray();
	}
}
