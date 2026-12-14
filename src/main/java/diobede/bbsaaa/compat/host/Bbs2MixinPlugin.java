package diobede.bbsaaa.compat.host;

import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import org.objectweb.asm.tree.ClassNode;

import java.util.List;
import java.util.Set;

/** Never apply upstream-only hooks to CML or FS. */
public final class Bbs2MixinPlugin implements IMixinConfigPlugin
{
    @Override
    public void onLoad(String mixinPackage)
    {}

    @Override
    public String getRefMapperConfig()
    {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName)
    {
        return HostLanguageAdapter.isBbs2();
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets)
    {}

    @Override
    public List<String> getMixins()
    {
        /* Register BBS 2 mixins dynamically so dev CML runs (where bbs2 compat classes are not on the classpath)
         * never attempt to load them before shouldApplyMixin runs. */
        return HostLanguageAdapter.isBbs2()
            ? List.of("BbsClientMixin", "FormCategoriesMixin", "FilmShutdownMixin")
            : List.of();
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo)
    {}

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo)
    {}
}
