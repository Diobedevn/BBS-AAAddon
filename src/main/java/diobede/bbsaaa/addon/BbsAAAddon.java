package diobede.bbsaaa.addon;

import diobede.bbsaaa.BBSAAaddon;
import diobede.bbsaaa.forms.AAAParticleForm;

import mchorse.bbs_mod.api.BBSAddonMod;
import mchorse.bbs_mod.api.Subscribe;
import mchorse.bbs_mod.api.events.RegisterFormsEvent;
import mchorse.bbs_mod.api.events.RegisterSourcePacksEvent;
import mchorse.bbs_mod.resources.Link;

public class BbsAAAddon implements BBSAddonMod
{
    /* CML 3.0-beta-12 renumbered BBSApi.VERSION back to 1 (it was 2 up to beta-11); asking for 2 makes AddonLoader
     * reject this addon on beta-12. 1 is accepted by every CML host. */
    @Override
    public int requiredApiVersion()
    {
        return 1;
    }

    @Subscribe
    public void forms(RegisterFormsEvent event)
    {
        event.register(Link.bbs("aaa_particle"), AAAParticleForm.class);
    }

    @Subscribe
    public void resources(RegisterSourcePacksEvent event)
    {
        event.registerAddon(BBSAAaddon.MOD_ID, BbsAAAddon.class);
    }
}
