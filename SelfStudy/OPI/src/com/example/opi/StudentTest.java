package com.example.opi;

public class StudentTest {
    public static void main(String[] args) {
        //要求1：创建数组存储学生对象
        Student[] arr = new Student[3];
        Student s1 = new Student("张三",18,1001);
        Student s2 = new Student("李四",19,1002);
        Student s3 = new Student("王五",20,1003);
        arr[0] = s1;
        arr[1] = s2;
        arr[2] = s3;
        Student s4 = new Student("赵六",20,1004);
        boolean flag = contains(arr,s4.getId());
        if(flag){
            //已存在---不用添加
            System.out.println("该学生已存在,请重新输入");
        }else{
            //不存在----就可以把学生存进数组
            //1.数组已经存满-----创建一个新的数组  新数组长度=老数组长度+1
            //2，数组没有存满-----直接添加
            int count = getCount(arr);
            if(count == arr.length){
                //数组已经存满
                //创建一个新的数组，新数组长度=老数组长度+1
               Student[] newArr = creatNewArr(arr);
               //把s4添加到新数组
               newArr[count] = s4;
               printArr(newArr);
            }else{
                //数组没有存满-----直接添加
                //[stu1,stu2,null]
                //getCount的深层意思：下一次添加数据，就是count索引的位置
                arr[count] = s4;
                printArr(arr);
            }
        }

    }
    //遍历数组信息的方法
    public static void printArr(Student[] arr){
        for (int i = 0; i < arr.length; i++) {
            Student s = arr[i];
            if(s != null){
                System.out.println(s.getName() + "," + s.getAge() + "," + s.getId());
            }
        }
    }
    public static Student[] creatNewArr(Student[] arr){
        Student[] newArr = new Student[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            //把老数组的数据赋值给新数组
             newArr[i] = arr[i];
        }
        return newArr;
    }
    //定义一个方法判断数组存了几个元素
    public static int getCount(Student[] arr){
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] != null){
                count++;
            }
        }
        return count;
    }
    //1。我要干嘛
    //2.我干这件事，需要什么才能完成
    //3.调用处是否需要继续使用方法的结果
    //判断数组是否存满
    //对数组中id元素唯一判断
    public static boolean contains(Student[] arr,int id){
        for (int i = 0; i < arr.length; i++) {
            Student s =  arr[i];
            if(s != null){
                int sid = s.getId();
                if(sid==id){
                    return true;
              }
            }
        }
        return false;
    }


}
