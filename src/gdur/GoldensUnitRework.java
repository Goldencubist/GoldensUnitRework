package gdur;

import arc.*;
import arc.util.*;
import mindustry.game.EventType.*;
import mindustry.mod.*;
import mindustry.type.Weapon;
import mindustry.ui.dialogs.*;
import mindustry.entities.bullet.MissileBulletType;
import mindustry.type.UnitType;
import mindustry.Vars;
import mindustry.ctype.ContentType;
import mindustry.graphics.Pal;


public class GoldensUnitRework extends Mod{

    public GoldensUnitRework(){
        Log.info("Loaded Golden's Unit Rework.");

        //listen for game load event
        Events.on(ClientLoadEvent.class, e -> {
            //show dialog upon startup
            Time.runTask(10f, () -> {
                BaseDialog dialog = new BaseDialog("Mod");
                dialog.cont.add("Your units have been rebalanced!!!").row();
                dialog.cont.add("Please note that the mod is not finished yet and will be updated").row();
                dialog.cont.button("Ok", dialog::hide).size(100f, 50f);
                dialog.show();
            });
        });
    }

    @Override
    public void loadContent(){
        Log.info("Loading reign's modifications");
        var ReignSwarmerBullet = new MissileBulletType(4.2f, 42){{
            homingPower = 0.08f;
            width = 8f;
            height = 8f;
            shrinkX = shrinkY = 0f;
            homingRange = 80f;
            splashDamageRadius = 25f;
            splashDamage = 25f;
            lifetime = 62f;
            lightningDamage = 20;
            lightning = 4;
            lightningLength = 10;

            hitColor = backColor = trailColor = Pal.surgeAmmoBack;
            frontColor = Pal.surgeAmmoFront;
        }};
        var ReignSwarmer = new Weapon("unit-rework-reign-swarmer"){{
            reload = 15f;
            x = 8f;
            y = 4f;
            rotate = true;
            rotateSpeed = 1.5f;
            inaccuracy = 10f;
            bullet = ReignSwarmerBullet;
        }};
        UnitType reign = (UnitType) Vars.content.getByName(ContentType.unit, "reign");
        reign.weapons.forEach(weapon -> weapon.reload = 20f);
        reign.weapons.add(ReignSwarmer);

        UnitType scepter = (UnitType) Vars.content.getByName(ContentType.unit, "scepter");
        int maxIndex = scepter.weapons.size - 1;
        for (int i = 0; i < maxIndex; i++) {
            if (scepter.weapons.get(i).name.equals("scepter-mount")) {
                maxIndex -= 1; scepter.weapons.remove(i);
            } else if (scepter.weapons.get(i).name.equals("scepter-weapon")) {
                scepter.weapons.get(i).reload = 75;
            }
        }
    }
}
