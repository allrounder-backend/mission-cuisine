package mission;

import static org.junit.jupiter.api.Assertions.assertTrue;
import api.TestEnvironment;
import java.util.List;
import org.junit.jupiter.api.Test;

public class ApplicationTest extends TestEnvironment {
    @Test
    void testApplication() {
    }

    @Test
    void 알리오올리오_재료입력시_추천요리에_포함되어야_한다() {
        // given: 입력값을 run()의 List<String> 형태로 전달
//        run(List.of("스파게티면, 마늘, 올리브오일, 소금, 칠리 플레이크, 참외즙, 크림, 적포도주"));
        run(List.of("불고기, 무순"));


        // then: 출력 결과를 검증
        String output = output();
        assertTrue(output.contains("추천 요리:"), "추천 요리 타이틀이 출력되지 않음");
//        assertTrue(output.contains("알리오 올리오"), "알리오 올리오가 추천되지 않음");
        assertTrue(output.contains("불백 타르타르"), "알리오 올리오가 추천되지 않음");
    }

    @Override
    public void runMain() {
        try {
            Application.main(new String[]{});
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
