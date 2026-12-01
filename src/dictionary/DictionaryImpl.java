package dictionary;

import java.util.*;

public class DictionaryImpl implements Dictionary {

    private Map<String, List<String>> words = new HashMap<>();

    @Override
    public void defineWord(String word, String definition)
            throws AlreadyDefinedException {

        if (!words.containsKey(word)) {
            words.put(word, new ArrayList<>());
        }

        if (words.get(word).contains(definition)) {
            throw new AlreadyDefinedException("Definition already defined");
        }

        words.get(word).add(definition);
    }

    @Override
    public List<String> getDefinitions(String word)
            throws NotDefinedException {

        if (!words.containsKey(word)) {
            throw new NotDefinedException("Word not defined");
        }

        return words.get(word);
    }
}