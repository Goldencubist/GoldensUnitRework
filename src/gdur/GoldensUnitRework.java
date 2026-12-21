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


public class GoldensUnitRework extends Mod{

    public GoldensUnitRework(){
        Log.info("Loaded Golden's Unit Rework.");

        //listen for game load event
        Events.on(ClientLoadEvent.class, e -> {
            //show dialog upon startup
            Time.runTask(10f, () -> {
                BaseDialog dialog = new BaseDialog("frog");
                dialog.cont.add("The mod works").row();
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
            splashDamageRadius = 35f;
            splashDamage = 45f;
            lifetime = 62f;
        }};
        var ReignSwarmer = new Weapon("reign-swarmer"){{
            x = 4f;
            y = 0f;
            rotate = true;
            shooty = 3.5f;
            bullet = ReignSwarmerBullet;
        }};
        UnitType reign = (UnitType) Vars.content.getByName(
            ContentType.unit, "reign"
        );
        reign.weapons.add(ReignSwarmer);
    }
}
