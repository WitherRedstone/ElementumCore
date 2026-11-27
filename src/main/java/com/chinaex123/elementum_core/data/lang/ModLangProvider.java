package com.chinaex123.elementum_core.data.lang;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.data.lang.entry.ECLangEntries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

/**
 * 语言文件生成基类。
 */
public abstract class ModLangProvider extends LanguageProvider {

    protected ModLangProvider(PackOutput output, String locale) {
        super(output, ElementumCore.MODID, locale);
    }

    protected abstract String text(ECLangEntries.Entry entry);

    @Override
    protected void addTranslations() {
        for (ECLangEntries.Entry entry : ECLangEntries.ALL) {
            add(entry.key(), text(entry));
        }
    }
}
