import org.example.Main;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class RPSTest {
    @Test
    public void get15() {
        List<String> input = List.of(
                "A Y",
                "B X",
                "C Z"
        );

        assertEquals(15, Main.calculateTotalScore(input));
    }

    @Test
    public void testWin() {
        assertEquals(8, Main.scoreRound('A', 'Y'));
    }

    @Test
    public void testLoss() {
        assertEquals(1, Main.scoreRound('B', 'X'));
    }

    @Test
    public void testDraw() {
        assertEquals(6, Main.scoreRound('C', 'Z'));
    }
}
