package com.chinaex123.elementum_core.data.lang;

import com.chinaex123.elementum_core.data.lang.entry.ECLangEntries;
import net.minecraft.data.PackOutput;

/** 简体中文（zh_cn）语言文件生成。 */
public class ModZhCnLangProvider extends ModLangProvider {

    public ModZhCnLangProvider(PackOutput output) {
        super(output, "zh_cn");
    }

    @Override
    protected String text(ECLangEntries.Entry entry) {
        return entry.zh();
    }
}
