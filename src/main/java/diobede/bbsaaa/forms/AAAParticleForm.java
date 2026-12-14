package diobede.bbsaaa.forms;

import mchorse.bbs_mod.forms.forms.Form;
import mchorse.bbs_mod.resources.Link;
import mchorse.bbs_mod.settings.values.core.ValueLink;
import mchorse.bbs_mod.settings.values.core.ValueString;
import mchorse.bbs_mod.settings.values.numeric.ValueBoolean;
import mchorse.bbs_mod.settings.values.numeric.ValueFloat;
import mchorse.bbs_mod.settings.values.numeric.ValueInt;

/**
 * AAA Particle Form
 *
 * This form renders Effekseer particles using the AAA Particles mod.
 * Supports playback control and CML transforms. Legacy properties remain saved
 * so existing projects and animation tracks keep their original values.
 */
public class AAAParticleForm extends Form
{
    /* Effect path - the .efkefc file path relative to assets/effeks/ */
    public final ValueLink effect = new ValueLink("effect", null);

    /* Preview image for the form list */
    public final ValueLink preview = new ValueLink("preview", null);

    /* Bone attachment - attach particle to a specific bone on parent model */
    public final ValueString bone = new ValueString("bone", "");

    /* Playback control */
    public final ValueBoolean paused = new ValueBoolean("paused", false);
    public final ValueBoolean restart = new ValueBoolean("restart", false);
    public final ValueBoolean loop = new ValueBoolean("loop", true);
    public final ValueInt duration = new ValueInt("duration", 0);

    /* Speed multiplier for particle playback */
    public final ValueFloat speed = new ValueFloat("speed", 1F);

    /* Legacy uniform multiplier; new forms should use CML's transform scale. */
    public final ValueFloat particleScale = new ValueFloat("particleScale", 1F);

    /* Effekseer dynamic inputs (indices 0-3) */
    public final ValueFloat dynamicInput0 = new ValueFloat("dynamicInput0", 0F);
    public final ValueFloat dynamicInput1 = new ValueFloat("dynamicInput1", 0F);
    public final ValueFloat dynamicInput2 = new ValueFloat("dynamicInput2", 0F);
    public final ValueFloat dynamicInput3 = new ValueFloat("dynamicInput3", 0F);

    /* Effekseer triggers (indices 0-3), fired on rising edge */
    public final ValueBoolean trigger0 = new ValueBoolean("trigger0", false);
    public final ValueBoolean trigger1 = new ValueBoolean("trigger1", false);
    public final ValueBoolean trigger2 = new ValueBoolean("trigger2", false);
    public final ValueBoolean trigger3 = new ValueBoolean("trigger3", false);

    /* Sorting layer - higher values render on top */
    public final ValueInt sortingLayer = new ValueInt("sortingLayer", 0);

    /* Whether to use world space or local space */
    public final ValueBoolean worldSpace = new ValueBoolean("worldSpace", false);

    public AAAParticleForm()
    {
        super();

        this.effect.invisible();
        this.preview.invisible();

        // Retain serialized data without advertising controls that are not applied
        // by the renderer. Visibility only affects CML's property picker.
        this.bone.invisible();
        this.duration.invisible();
        this.sortingLayer.invisible();
        this.worldSpace.invisible();

        this.add(this.effect);
        this.add(this.preview);
        this.add(this.bone);
        this.add(this.paused);
        this.add(this.restart);
        this.add(this.loop);
        this.add(this.duration);
        this.add(this.speed);
        this.add(this.particleScale);
        this.add(this.dynamicInput0);
        this.add(this.dynamicInput1);
        this.add(this.dynamicInput2);
        this.add(this.dynamicInput3);
        this.add(this.trigger0);
        this.add(this.trigger1);
        this.add(this.trigger2);
        this.add(this.trigger3);
        this.add(this.sortingLayer);
        this.add(this.worldSpace);
    }

    public float getDynamicInput(int index)
    {
        return switch (index)
        {
            case 0 -> this.dynamicInput0.get();
            case 1 -> this.dynamicInput1.get();
            case 2 -> this.dynamicInput2.get();
            case 3 -> this.dynamicInput3.get();
            default -> 0F;
        };
    }

    public boolean getTrigger(int index)
    {
        return switch (index)
        {
            case 0 -> this.trigger0.get();
            case 1 -> this.trigger1.get();
            case 2 -> this.trigger2.get();
            case 3 -> this.trigger3.get();
            default -> false;
        };
    }

    @Override
    public String getDefaultDisplayName()
    {
        Link effectLink = this.effect.get();

        if (effectLink == null)
        {
            return "bbs:aaa";
        }

        String path = effectLink.path;

        if (path == null || path.isEmpty())
        {
            return "bbs:aaa";
        }

        /* Extract just the filename without extension */
        int lastSlash = path.lastIndexOf('/');
        String name = lastSlash >= 0 ? path.substring(lastSlash + 1) : path;

        if (name.endsWith(".efkefc"))
        {
            name = name.substring(0, name.length() - 7);
        }

        return name;
    }
}
