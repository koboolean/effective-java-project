package chapter01.item05.staticutils;

import org.junit.jupiter.api.Test;
import part1.chapter01.item05.staticutils.SpellChecker;

import static org.junit.jupiter.api.Assertions.*;

class SpellCheckerTest {

    @Test
    void isValid() {
        assertTrue(SpellChecker.isValid("test"));
    }

}
