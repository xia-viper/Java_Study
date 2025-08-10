package com.example.opi;
//删除数组元素
//要求：根据id查找元素,如果找到,就删除该元素
//如果没有找到,就提示"该元素不存在,删除失败"
public class StudentTest2 {
    public static void main(String[] args) {
        Student[] arr = new Student[3];
        Student s1 = new Student("张三",18,1001);
        Student s2 = new Student("李四",19,1002);
        Student s3 = new Student("王五",20,1003);
        arr[0] = s1;
        arr[1] = s2;
        arr[2] = s3;
        int index = getIndex(arr, 1003);
        System.out.println("删除的索引为：" + index);
        if(index >= 0){
            arr[index] = null;
            System.out.println("删除成功,删除的元素为：");
        }else{
            System.out.println("该元素不存在,删除失败");
        }
        printArr(arr);
    }

    //找出需要删除元素的索引
    public static int getIndex(Student[] arr, int id){
        for (int i = 0; i < arr.length; i++) {
            Student s = arr[i];
            if(s != null){
                int sid = s.getId();
                if(sid==id){
                    return i;
                }
            }
        }
        return -1;
    }

    //遍历数组
    public static void printArr(Student[] arr){
        for (int i = 0; i < arr.length; i++) {
            Student s = arr[i];
            if(s != null){
                System.out.println(s.getName() + "," + s.getAge() + "," + s.getId());
            }
        }
    }
}
