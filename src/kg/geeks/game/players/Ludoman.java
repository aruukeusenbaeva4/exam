package kg.geeks.game.players;

import kg.geeks.game.logic.RPG_Game;

import java.util.Random;

public class Ludoman extends Hero {


    public Ludoman(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.DICE_SLAVE);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        Random random = new Random();
        int randomIndex = random.nextInt(heroes.length);
        int dice_1 = (RPG_Game.random.nextInt(6)+1);
        int dice_2 = (RPG_Game.random.nextInt(6)+1);
        int friendly_fire = dice_1 + dice_2;
        int damage = dice_1 * dice_2;
        if(dice_1 == dice_2){
            boss.setHealth(boss.getHealth() - damage);
            System.out.println("\uD83C\uDF40Dice King helped heroes this time for: " + damage
                    + " points!" + "Dice 1->  " + dice_1 + " Dice 2->  "  + dice_1 +"\uD83C\uDF40");
        }if(dice_1 != dice_2){
            heroes[randomIndex].setHealth(heroes[randomIndex].getHealth() - friendly_fire);
            System.out.println("☄\uFE0FDice King unfortunately attacking " + heroes[randomIndex].getName() +" from his command for "+ friendly_fire + " points!☄\uFE0F");
            System.out.println("Dice 1->" + dice_1 + " Dice 2-> " + dice_2);
        }

        }

    }

