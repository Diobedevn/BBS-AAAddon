package diobede.bbsaaa.forms;

import mchorse.bbs_mod.BBSMod;
import mchorse.bbs_mod.forms.FormCategories;
import mchorse.bbs_mod.forms.categories.FormCategory;
import mchorse.bbs_mod.forms.forms.Form;
import mchorse.bbs_mod.forms.sections.FormSection;
import mchorse.bbs_mod.l10n.L10n;
import mchorse.bbs_mod.l10n.keys.IKey;
import mchorse.bbs_mod.resources.Link;
import mchorse.bbs_mod.settings.values.numeric.ValueBoolean;
import mchorse.bbs_mod.ui.UIKeys;

import java.util.List;

/**
 * Form palette section that lists the AAA particle form.
 */
public class AAAParticleSection extends FormSection
{
    private List<FormCategory> categories = List.of();

    public AAAParticleSection(FormCategories parent)
    {
        super(parent);
    }

    public IKey getTitle()
    {
        return L10n.lang("bbsaaa.ui.forms.categories.aaa_particles");
    }

    @Override
    public void initiate()
    {
        Form form = BBSMod.getForms().create(Link.bbs("aaa_particle"));

        if (form == null)
        {
            this.categories = List.of();
            return;
        }

        for (FormCategory category : this.parent.getAllCategories())
        {
            if (UIKeys.FORMS_CATEGORIES_EXTRA.equals(category.title))
            {
                boolean exists = category.getForms().stream().anyMatch(entry -> entry instanceof AAAParticleForm);

                if (!exists)
                {
                    category.addForm(form);
                }

                this.categories = List.of();
                return;
            }
        }

        FormCategory category = new FormCategory(this.getTitle(), new ValueBoolean("bbs-aaaddon_aaa_particles", true));

        category.addForm(form);

        this.categories = List.of(category);
    }

    @Override
    public List<FormCategory> getCategories()
    {
        return this.categories;
    }
}
