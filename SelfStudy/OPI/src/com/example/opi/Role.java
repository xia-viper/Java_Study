package com.example.opi;

import java.util.Random;

public class Role {
    private String name;
    private int blood;
    private String gender;
    private String face;
    private int age;

    String[] boyfaces = {"风流俊雅","气宇轩昂","相貌英俊","五官端正","相貌平平"};
    String[] girlfaces = {"秀人爱","气质佳","相貌平平","五官端正","相貌英俊"};

    String[] attack_disc ={
            "%s使出大鹏展翅，击退了%s",
            "%s使出大飞冲天，放倒了%s",
            "%s使出擒拿术，抓住%s的胳膊",
            "%s使用乌鸦坐飞机，击倒了%s"
    };

    public Role(String name, int blood, String gender, int age) {
        this.name = name;
        this.blood = blood;
        this.gender = gender;
        setFace(gender);
        this.age = age;
    }

   public Role(){

   }
//   public Role(String name, int blood) {
//        this.name = name;
//        this.blood = blood;
//    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setFace(String gender) {
        Random rand = new Random();
        if(gender == "男"){
            int index = rand.nextInt(boyfaces.length);
            this.face = boyfaces[index];
        }else if(gender == "女"){
            int index = rand.nextInt(girlfaces.length);
            this.face = girlfaces[index];
        }else{
            this.face = "惨不忍睹";
        }

        this.face = face;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setBlood(int blood) {
        this.blood = blood;
    }
    public int getBlood() {
        return blood;
    }

    public String getName() {
        return name;
    }
    public String getGender() {
        return gender;
    }
    public String getFace() {
        return face;
    }
    public int getAge() {
        return age;
    }
    public void attack(Role role){
        Random r = new Random();
        int index = r.nextInt(attack_disc.length);
        String KongFu = attack_disc[index];
        System.out.printf(String.format(KongFu,this.getName(),role.getName()));
        System.out.println();
       //记录伤害
        int hurt = r.nextInt(20) + 1;
        int remainBlood = role.getBlood() - hurt;
        role.setBlood(remainBlood);
        remainBlood = remainBlood < 0?0:remainBlood;
        role.setBlood(remainBlood);
        System.out.println(this.getName() + "举起石头扔向" + role.getName() +
                "，造成了" + hurt + "的伤害," + role.getName() + "还剩" + remainBlood + "血量");
    }
    public void show(){
        System.out.println("姓名为:" + getName());
        System.out.println("性别为:" + getGender());
        System.out.println("年龄为:" + getAge());
        System.out.println("面目为:" + getFace());
        System.out.println("血量为:" + getBlood());
        System.out.println("------------------");
    }
}
