package com.chinaex123.elementum_core.data.lang;

import com.chinaex123.elementum_core.ElementumCore;
import com.chinaex123.elementum_core.data.lang.entry.ECLangEntries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

/** 语言文件生成基类。 */
public abstract class ModLangProvider extends LanguageProvider {

    protected ModLangProvider(PackOutput output, String locale) {
        super(output, ElementumCore.MODID, locale);
    }

    protected abstract String text(ECLangEntries.Entry entry);

    @Override
    protected void addTranslations() {
        String blockPrefix = "block." + ElementumCore.MODID + ".";
        java.util.Set<String> existing = new java.util.HashSet<>();
        for (ECLangEntries.Entry entry : ECLangEntries.ALL) {
            existing.add(entry.key());
        }
        for (ECLangEntries.Entry entry : ECLangEntries.ALL) {
            String key = entry.key();
            String value = text(entry);
            add(key, value);
            if (key.startsWith(blockPrefix)) {
                String itemKey = "item." + key.substring("block.".length());
                if (!existing.contains(itemKey)) {
                    add(itemKey, value);
                }
            }
        }
    }
}
