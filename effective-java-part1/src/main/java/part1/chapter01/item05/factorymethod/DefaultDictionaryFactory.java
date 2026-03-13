package part1.chapter01.item05.factorymethod;

import part1.chapter01.item05.DefaultDictionary;
import part1.chapter01.item05.Dictionary;

public class DefaultDictionaryFactory implements DictionaryFactory {
    @Override
    public Dictionary getDictionary() {
        return new DefaultDictionary();
    }
}
