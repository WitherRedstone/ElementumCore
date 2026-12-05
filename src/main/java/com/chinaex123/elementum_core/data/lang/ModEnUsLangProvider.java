package com.chinaex123.elementum_core.data.lang;

import com.chinaex123.elementum_core.data.lang.entry.ECLangEntries;
import net.minecraft.data.PackOutput;

/** 英文语言文件生成。 */
public class ModEnUsLangProvider extends ModLangProvider {

    public ModEnUsLangProvider(PackOutput output) {
        super(output, "en_us");
    }

    @Override
    protected String text(ECLangEntries.Entry entry) {
        return entry.en();
    }
}
