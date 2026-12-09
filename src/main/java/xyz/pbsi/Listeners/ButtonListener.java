package xyz.pbsi.Listeners;


import net.dv8tion.jda.api.components.label.Label;
import net.dv8tion.jda.api.components.textinput.TextInput;
import net.dv8tion.jda.api.components.textinput.TextInputStyle;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.modals.Modal;

public class ButtonListener extends ListenerAdapter {

    @Override
    public void onButtonInteraction(ButtonInteractionEvent event) {
            if(event.getComponentId().equals("open-survey"))
            {
                survey(event);
            }
            if(event.getComponentId().equals("git-signup"))
            {
                gitSignup(event);
            }
    }


    private void gitSignup(ButtonInteractionEvent event)
    {
       TextInput username = TextInput.create("username", TextInputStyle.SHORT)
               .setPlaceholder("Please type in a username!")
               .setMinLength(3)
               .setMaxLength(16)
               .setRequired(true)
               .build();
        TextInput fullName = TextInput.create("full-name", TextInputStyle.SHORT)
                .setPlaceholder("Please type in a display name!")
                .setMinLength(1)
                .setMaxLength(32)
                .setRequired(true)
                .build();
        TextInput email = TextInput.create("email", TextInputStyle.SHORT)
                .setPlaceholder("Please type in your email! (Personal / School)")
                .setMinLength(3)
                .setMaxLength(64)
                .setRequired(true)
                .build();
       Modal modal = Modal.create("git-signup", "Signup")
               .addComponents(
                       Label.of("Username", username),
                       Label.of("Display Name", fullName),
                       Label.of("Email", email)
               ).build();
       event.replyModal(modal).queue();
    }
    private void survey(ButtonInteractionEvent event)
    {
        event.reply("This survey has ended!").setEphemeral(true).queue();
    }
}
