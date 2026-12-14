package diobede.bbsaaa;

import mchorse.bbs_mod.BBSMod;
import mchorse.bbs_mod.api.AddonContext;
import mchorse.bbs_mod.api.Subscribe;
import mchorse.bbs_mod.api.client.events.RegisterFormSectionsEvent;
import mchorse.bbs_mod.resources.Link;

public class BbsAAClientAddon extends ParticleClientRegistration
{

    /* CML 3.0-beta-12 renumbered BBSApi.VERSION back to 1 (it was 2 up to beta-11); asking for 2 makes AddonLoader
     * reject this addon on beta-12. 1 is accepted by every CML host. */
    @Override
    public int requiredApiVersion()
    {
        return 1;
    }

    @Override
    public void initialize(AddonContext context)
    {
        this.initializeClient();
    }

    @Override
    public void shutdown(AddonContext context)
    {
        this.shutdownClient();
    }

    @Subscribe
    public void sections(RegisterFormSectionsEvent event)
    {
        event.registerExtraForm(() -> BBSMod.getForms().create(Link.bbs("aaa_particle")));
    }

}
