package part1.chapter01.item05.factorymethod;

import part1.chapter01.item05.DefaultDictionary;
import part1.chapter01.item05.Dictionary;
import part1.chapter01.item05.MockDictionary;

public class MockDictionaryFactory implements DictionaryFactory {
    @Override
    public Dictionary getDictionary() {
        return new MockDictionary();
    }
}
