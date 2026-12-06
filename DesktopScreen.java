package com.darkplayz.pocketvm.client;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;
public class DesktopScreen extends Screen {
 private String app="desktop";
 public DesktopScreen(){super(new LiteralText("PocketVM Desktop"));}
 @Override protected void init(){
  int x=Math.max(8,width/2-100), y=Math.max(8,height/2-65);
  addButton(new ButtonWidget(x,y+35,90,22,new LiteralText("Files"),b->app="files"));
  addButton(new ButtonWidget(x+98,y+35,90,22,new LiteralText("Terminal"),b->app="terminal"));
  addButton(new ButtonWidget(x,y+63,90,22,new LiteralText("Notes"),b->app="notes"));
  addButton(new ButtonWidget(x+98,y+63,90,22,new LiteralText("Settings"),b->app="settings"));
  addButton(new ButtonWidget(x+49,y+105,90,20,new LiteralText("Desktop"),b->app="desktop"));
  addButton(new ButtonWidget(width-78,height-25,70,20,new LiteralText("Power off"),b->close()));
 }
 @Override public void render(MatrixStack m,int mx,int my,float delta){
  fill(m,0,0,width,height,0xFF101722); fill(m,0,0,width,height/2,0xFF17283A); fill(m,width/3,height/3,width,height,0xFF182D42);
  fill(m,0,height-25,width,height,0xEE0B111A);
  int w=Math.min(300,width-24),h=Math.min(185,height-48),x=(width-w)/2,y=(height-h)/2-5;
  fill(m,x,y,x+w,y+h,0xF0222E3D); fill(m,x,y,x+w,y+22,0xFF26394D);
  drawText(m,textRenderer,"POCKETVM / "+app.toUpperCase(),x+9,y+7,0xFFEAF3FF);
  if(app.equals("desktop")){drawCenteredText(m,textRenderer,"Welcome to PocketVM",width/2,y+43,0xFFFFFFFF);drawCenteredText(m,textRenderer,"A Linux-inspired desktop",width/2,y+61,0xFFB8C9DA);drawCenteredText(m,textRenderer,"Choose an app below",width/2,y+91,0xFFB8C9DA);}
  if(app.equals("files")){drawText(m,textRenderer,"/home/player",x+12,y+42,0xFF8FC7FF);drawText(m,textRenderer,"Documents   Downloads   Pictures",x+12,y+65,0xFFEAF3FF);drawText(m,textRenderer,"Demo storage only",x+12,y+95,0xFF9EAFBF);}
  if(app.equals("terminal")){drawText(m,textRenderer,"player@pocketvm:~$ neofetch",x+12,y+42,0xFF8FE3B0);drawText(m,textRenderer,"PocketVM OS / simulated shell",x+12,y+65,0xFFEAF3FF);drawText(m,textRenderer,"Kernel: not emulated",x+12,y+84,0xFFEAF3FF);drawText(m,textRenderer,"player@pocketvm:~$ _",x+12,y+112,0xFF8FE3B0);}
  if(app.equals("notes")){drawText(m,textRenderer,"Pocket Notes",x+12,y+43,0xFFFFFFFF);drawText(m,textRenderer,"Note editor coming in a later build.",x+12,y+66,0xFFCBD8E5);}
  if(app.equals("settings")){drawText(m,textRenderer,"Theme: Midnight Blue",x+12,y+43,0xFFEAF3FF);drawText(m,textRenderer,"Host: Android / Zalith",x+12,y+65,0xFFEAF3FF);drawText(m,textRenderer,"Disk: simulated",x+12,y+87,0xFFEAF3FF);}
  super.render(m,mx,my,delta); drawText(m,textRenderer,"PocketVM",8,height-17,0xFFB8C9DA);
 }
 @Override public boolean shouldPause(){return false;}
}
