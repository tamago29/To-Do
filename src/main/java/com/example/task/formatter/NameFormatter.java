package com.example.task.formatter;

import java.text.Normalizer;
import java.text.ParseException;
import java.util.Locale;

import org.springframework.format.Formatter;

public class NameFormatter implements Formatter<String>{
	
	@Override
    public String parse(String text, Locale locale) throws ParseException {
        if (text == null) return null;
        
        // 全角英数字を半角に変換
        String normalized = Normalizer.normalize(text, Normalizer.Form.NFKC);
        return normalized;
    }

    @Override
    public String print(String object, Locale locale) {
        
        return object;
    }

}
