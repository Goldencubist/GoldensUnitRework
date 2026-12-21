package gdur;

import arc.*;
import arc.util.*;
import mindustry.game.EventType.*;
import mindustry.mod.*;
import mindustry.type.Weapon;
import mindustry.ui.dialogs.*;

public class GoldensUnitRework extends Mod{

    public GoldensUnitRework(){
        Log.info("Loaded Golden's Unit Rework.");

        //listen for game load event
        Events.on(ClientLoadEvent.class, e -> {
            //show dialog upon startup
            Time.runTask(10f, () -> {
                BaseDialog dialog = new BaseDialog("frog");
                dialog.cont.add("behold").row();
                //mod sprites are prefixed with the mod name (this mod is called 'example-java-mod' in its config)
                dialog.cont.image(Core.atlas.find("unit-rework-frog")).pad(20f).row();
                dialog.cont.button("I see", dialog::hide).size(100f, 50f);
                dialog.show();
            });
        });
    }

    @Override
    public void loadContent(){
        Log.info("Loading some example content.");
        MissileBulletType ReignSwarmerBullet = new MissileBulletType(3.7f, 18){{
            width = 8f;
            height = 8f;
            shrinkY = 0f;
            splashDamageRadius = 25f;
            splashDamage = 25f * 1.4f;
            hitEffect = Fx.blastExplosion;
            despawnEffect = Fx.blastExplosion;
            ammoMultiplier = 4f;
            lightningDamage = 10;
            lightning = 2;
            lightningLength = 10;        
            hitColor = backColor = trailColor = Pal.surgeAmmoBack;
            frontColor = Pal.surgeAmmoFront;
        }};
        Weapon ReignSwarmer = new Weapon("unit-rework-reign-swarmer");
        ReignSwarmer.x = 5f; ReignSwarmer.y = 12f; ReignSwarmer.reload = 12f; ReignSwarmer.inaccuracy = 10f;
        ReignSwarmer.bullet = ReignSwarmerBullet;
        UnitTypes.reign.weapons.add(ReignSwarmer);
    }

}
