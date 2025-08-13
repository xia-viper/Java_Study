package com.object.exp;

import java.util.StringJoiner;

//Cloneable中没有抽象方法，只是一个标记接口
//如果一个类实现了Cloneable接口，就可以调用clone()方法
//如果一个类没有实现Cloneable接口，就不能调用clone()方法
public class User implements Cloneable{
    private int id;
    private String username;
    private String password;
    private String path;
    private int[] data;

    public User() {
    }
    public User(int id, String username, String password, String path, int[] data) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.path = path;
        this.data = data;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getPath() {
        return path;
    }
    public void setPath(String path) {
        this.path = path;
    }
    public int[] getData() {
        return data;
    }
    public void setData(int[] data) {
        this.data = data;
    }
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", path='" + path + '\'' +
                ", data=" + arrtoString() +
                '}';
    }

    private String arrtoString() {
        StringJoiner sj = new StringJoiner(", ", "[", "]");
        for (int i = 0; i < data.length; i++) {
            sj.add(data[i] + "");
        }
        return sj.toString();
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        //先把被克隆对象的数组获取出来
        int[] data = this.data;
        //创建新数组
        int[] newData = new int[data.length];
        //把被克隆对象的数组中的数据拷贝到新数组中
        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }
        //调用父类的clone()方法
        User u = (User) super.clone();
        //因为父类的clone()方法是protected的，所以只能在本类和子类中调用
        //所以这里只能用u调用
        u.data = newData;
        return u;
    }
}
