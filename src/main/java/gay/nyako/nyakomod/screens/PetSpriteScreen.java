package gay.nyako.nyakomod.screens;

import gay.nyako.nyakomod.NyakoComponents;
import gay.nyako.nyakomod.NyakoMod;
import gay.nyako.nyakomod.NyakoNetworking;
import gay.nyako.nyakomod.components.PetSpriteComponent;
import gay.nyako.nyakomod.networking.SetPetSpriteSettingsPayload;
import io.wispforest.owo.ui.base.BaseUIModelScreen;
import io.wispforest.owo.ui.component.ButtonComponent;
import io.wispforest.owo.ui.container.FlowLayout;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.widget.CheckboxWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.item.ItemStack;

public class PetSpriteScreen extends BaseUIModelScreen<FlowLayout> {
    ItemStack item;

    public PetSpriteScreen(ItemStack item) {
        super(FlowLayout.class, DataSource.asset(NyakoMod.id("pet_input")));

        this.item = item;
    }

    @Override
    protected void build(FlowLayout rootComponent) {
        var submitButton = rootComponent.childById(ButtonComponent.class, "submit");
        var textElement = rootComponent.childById(TextFieldWidget.class, "url-box");
        var petSizeElement = rootComponent.childById(TextFieldWidget.class, "pet-size-box");
        var checkboxWidget = rootComponent.childById(CheckboxWidget.class, "still-box");
        textElement.setMaxLength(250);

        PetSpriteComponent component = item.getOrDefault(NyakoComponents.PET_SPRITE, PetSpriteComponent.DEFAULT);

        textElement.setText(component.url());
        textElement.setCursorToStart(false);

        petSizeElement.setText(String.valueOf(component.size()));
        petSizeElement.setCursorToStart(false);

        checkboxWidget.checked = component.still();

        submitButton.onPress(button -> {
            var url = textElement.getText();
            if (url.startsWith("https://") && url.endsWith(".png")) {
                float size;

                try {
                    size = Float.parseFloat(petSizeElement.getText());
                } catch (Exception e) {
                    size = 2.0f;
                }

                ClientPlayNetworking.send(new SetPetSpriteSettingsPayload(url, size, checkboxWidget.isChecked()));

                MinecraftClient.getInstance().setScreen(null);
            }
        });
    }
}
