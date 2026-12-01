package gay.nyako.nyakomod.outcomes;

import gay.nyako.nyakomod.CondensedMatterOutcomeContainer;
import gay.nyako.nyakomod.data.CondensedMatterOutcome;
import gay.nyako.nyakomod.outcomes.fields.OutcomeField;

import java.util.ArrayList;

public class ChoiceOutcome extends CondensedMatterOutcome {
    private final ArrayList<CondensedMatterOutcomeContainer> choices;

    public ChoiceOutcome(ArrayList<CondensedMatterOutcomeContainer> choices) {
        super();
        this.choices = choices;
    }

    @Override
    public void apply(OutcomeContext context) {
        // Pick a random choice from the list of choices
        int randomIndex = context.world().random.nextInt(choices.size());
        CondensedMatterOutcomeContainer chosenOutcome = choices.get(randomIndex);

        chosenOutcome.apply(context);
    }
}
