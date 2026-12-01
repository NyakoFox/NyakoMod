package gay.nyako.nyakomod.screens;

import gay.nyako.nyakomod.NyakoMod;
import gay.nyako.nyakomod.entity.MonitorEntity;
import gay.nyako.nyakomod.networking.MonitorMovePayload;
import gay.nyako.nyakomod.networking.MonitorSetURLPayload;
import io.wispforest.owo.ui.base.BaseUIModelScreen;
import io.wispforest.owo.ui.component.ButtonComponent;
import io.wispforest.owo.ui.component.CheckboxComponent;
import io.wispforest.owo.ui.component.DiscreteSliderComponent;
import io.wispforest.owo.ui.container.FlowLayout;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.widget.TextFieldWidget;

public class MonitorScreen extends BaseUIModelScreen<FlowLayout> {
    MonitorEntity monitorEntity;

    public MonitorScreen(MonitorEntity monitorEntity) {
        super(FlowLayout.class, DataSource.asset(NyakoMod.id("monitor_input")));

        this.monitorEntity = monitorEntity;
    }


    @Override
    protected void build(FlowLayout rootComponent) {
        var submitButton = rootComponent.childById(ButtonComponent.class, "submit");
        var textElement = rootComponent.childById(TextFieldWidget.class, "url-box");
        var widthElement = rootComponent.childById(DiscreteSliderComponent.class, "width");
        var heightElement = rootComponent.childById(DiscreteSliderComponent.class, "height");

        var leftButton = rootComponent.childById(ButtonComponent.class, "left");
        var rightButton = rootComponent.childById(ButtonComponent.class, "right");
        var upButton = rootComponent.childById(ButtonComponent.class, "up");
        var downButton = rootComponent.childById(ButtonComponent.class, "down");

        var fillModeElement = rootComponent.childById(CheckboxComponent.class, "fill-mode");

        textElement.setMaxLength(250);
        textElement.setText(monitorEntity.getURL());
        textElement.setCursorToStart(false);
        widthElement.setFromDiscreteValue(monitorEntity.getMonitorWidth());
        heightElement.setFromDiscreteValue(monitorEntity.getMonitorHeight());

        //NyakoMod.LOGGER.info("Fill mode checkbox:");
        //NyakoMod.LOGGER.info(fillModeElement);
        fillModeElement.checked(monitorEntity.getFillMode());

        leftButton.onPress(button -> {
            ClientPlayNetworking.send(new MonitorMovePayload(monitorEntity.getUuid(), -1, 0, 0));
        });

        rightButton.onPress(button -> {
            ClientPlayNetworking.send(new MonitorMovePayload(monitorEntity.getUuid(), 1, 0, 0));
        });

        upButton.onPress(button -> {
            ClientPlayNetworking.send(new MonitorMovePayload(monitorEntity.getUuid(), 0, 1, 0));
        });

        downButton.onPress(button -> {
            ClientPlayNetworking.send(new MonitorMovePayload(monitorEntity.getUuid(), 0, -1, 0));
        });

        assert submitButton != null;
        submitButton.onPress(button -> {
            ClientPlayNetworking.send(new MonitorSetURLPayload(
                    textElement.getText(),
                    monitorEntity.getUuid(),
                    (int) widthElement.discreteValue(),
                    (int) heightElement.discreteValue(),
                    fillModeElement.isChecked()
            ));

            MinecraftClient.getInstance().setScreen(null);
        });
    }
}
