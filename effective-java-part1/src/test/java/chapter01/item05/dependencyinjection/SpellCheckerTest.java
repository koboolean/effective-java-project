package chapter01.item05.dependencyinjection;

import part1.chapter01.item05.MockDictionary;
import org.junit.jupiter.api.Test;
import part1.chapter01.item05.dependencyinjection.SpellChecker;

class SpellCheckerTest {

    @Test
    void isValid() {
        SpellChecker spellChecker = new SpellChecker(MockDictionary::new);
        spellChecker.isValid("test");
    }

}
