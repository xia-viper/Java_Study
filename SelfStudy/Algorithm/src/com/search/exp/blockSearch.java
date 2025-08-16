package com.search.exp;

public class blockSearch {
    public static void main(String[] args) {
        int[] arr = {16, 5, 9, 12, 21, 18,
                32, 23, 37, 26, 45, 34,
                50, 48, 61, 72, 66, 73
        };
        //创建三个块对象
        Block b1 = new Block(21, 0, 5);
        Block b2 = new Block(45, 6, 11);
        Block b3 = new Block(73, 12, 17);
        //创建一个数组，用于存储三个块对象，索引表
        Block[] blockArr = {b1, b2, b3};
        int num = 30;
        //调用方法
        int index = getIndex(blockArr, arr, num);
        System.out.println("查找的元素的索引为：" + index);
    }
    //定义一个方法，用于查找
    private static int getIndex(Block[] blockArr,int[] arr,int num) {
        int indexBlock = findIndex(blockArr, num);
        if (indexBlock == -1) {
            return -1;
        }
        int startIndex = blockArr[indexBlock].getStartIndex();
        int endIndex = blockArr[indexBlock].getEndIndex();
        for (int i = startIndex; i < endIndex; i++) {
            if (arr[i] == num) {
                return i;
            }
        }
        return -1;
    }

    //定义一个方法：确定num在哪一块
    private static int findIndex(Block[] blockArr, int num){
        for (int i = 0; i < blockArr.length; i++) {
            if(num <= blockArr[i].getMax()){
                return i;
            }
        }
        return -1;
    }
}

class Block{
    private int max;
    private int startIndex;
    private int endIndex;

    Block(){

    }
    Block(int max, int startIndex, int endIndex){
        this.max = max;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

    public int getMax() {
        return max;
    }

    public int getStartIndex() {
        return startIndex;
    }

    public int getEndIndex() {
        return endIndex;
    }

    public void setMax(int max) {
        this.max = max;
    }

    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }

    public void setEndIndex(int endIndex) {
        this.endIndex = endIndex;
    }
}