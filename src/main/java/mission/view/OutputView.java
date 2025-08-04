package mission.view;

import java.util.List;

public class OutputView {

    public static void printRecommendations(List<String> results) {
        if (results.isEmpty()) {
            System.out.println("해당 재료로 만들 수 있는 요리가 없습니다.");
        } else {
            System.out.println("추천 요리:");
            for (String r : results) {
                System.out.println(" - " + r);
            }
        }
    }
}
