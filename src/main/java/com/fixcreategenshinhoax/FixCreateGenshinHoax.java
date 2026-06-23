package com.fixcreategenshinhoax;

import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * 修复 "Create: Genshin Impact" (create_genshin_impact) 的自动下载行为
 * <p>
 * 原 mod 逻辑：检测到 {@code create} 已加载 → 打开原神下载页面
 * 本 mod 逻辑：Mixin 吞掉该操作
 * <p>
 * 套娃链：
 * <ol>
 *   <li>create — 机械动力</li>
 *   <li>create_genshin_impact — 加载 ① 就自动下载原神</li>
 *   <li>fix_create_genshin_hoax — 修掉 ② (本 mod)</li>
 * </ol>
 */
@Mod(FixCreateGenshinHoax.MODID)
public class FixCreateGenshinHoax {
    public static final String MODID = "fix_create_genshin_hoax";
    public static final Logger LOGGER = LogManager.getLogger();

    public FixCreateGenshinHoax() {
        LOGGER.info("已加载。create_genshin_impact 的原神下载已被阻止。");
        LOGGER.info("原神很好，但你不是这样让人下载的。");
    }
}
