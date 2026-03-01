package com.ardublock.translator.block.sensor;

import com.ardublock.translator.Translator;
import com.ardublock.translator.block.TranslatorBlock;

public class ReadMQ3 extends TranslatorBlock {

    public ReadMQ3(Translator translator, String codePrefix,
                   String codeSuffix, String label) {
        super(translator, codePrefix, codeSuffix, label);
    }

    @Override
    public String toCode() throws Exception {

        TranslatorBlock tb =
            this.getRequiredTranslatorBlockAtSocket(0);
        String pin = tb.toCode();

        String ret = "analogRead(" + pin + ")";
        return codePrefix + ret + codeSuffix;
    }
}