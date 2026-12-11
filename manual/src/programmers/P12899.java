package programmers;

// https://school.programmers.co.kr/learn/courses/30/lessons/12899
public class P12899 {
	public String solution(int n) {
		StringBuilder sb = new StringBuilder();

		while (n >= 1) {
			switch (n % 3) {
			case 1:
				sb.insert(0, "1");
				n /= 3;
				break;
			case 2:
				sb.insert(0, "2");
				n /= 3;
				break;
			case 0:
				sb.insert(0, "4");
				n = n / 3 - 1;
				break;
			}
		}

		return sb.toString();
	}
}
