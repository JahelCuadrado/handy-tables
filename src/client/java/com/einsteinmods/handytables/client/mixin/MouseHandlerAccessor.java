package com.einsteinmods.handytables.client.mixin;

import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * The cursor position vanilla keeps ({@code MouseHandler#xpos}, {@code #ypos}; 26.4 dropped their
 * public getters).
 */
@Mixin(MouseHandler.class)
public interface MouseHandlerAccessor {
  @Accessor("xpos")
  double handytables$xpos();

  @Accessor("ypos")
  double handytables$ypos();

  @Accessor("xpos")
  void handytables$setXpos(double xpos);

  @Accessor("ypos")
  void handytables$setYpos(double ypos);
}
