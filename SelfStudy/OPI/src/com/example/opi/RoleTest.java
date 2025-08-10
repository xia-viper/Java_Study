package com.example.opi;

public class RoleTest {
    public static void main(String[] args) {
        Role role1 = new Role("熊大",100,"男",20);
        Role role2 = new Role("光头强",100,"男",40);
        role1.show();
        role2.show();
        while(true){
            role1.attack(role2);
            if(role2.getBlood() == 0){
                System.out.println(role2.getName() + "死亡");
                break;
            }
            role2.attack(role1);
            if(role1.getBlood() == 0){
                System.out.println(role1.getName() + "死亡");
                break;
            }
        }

        System.out.println("游戏结束");
    }
}
