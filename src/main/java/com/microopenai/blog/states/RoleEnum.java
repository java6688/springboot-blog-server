package com.microopenai.blog.states;

public enum RoleEnum {
    ROOT {
        public String label() {
            return  "超级管理员";
        }
        public int value() {
            return 1;
        }
    },
    ADMIN {
        public String label() {
            return  "管理员";
        }
        public int value() {
            return 2;
        }
    },
    NORMAL {
        public String label() {
            return  "普通用户";
        }
        public int value() {
            return 3;
        }
    };
    public abstract String label();//定义抽象方法
    public abstract int value();//定义抽象方法

//    ADMIN(2),
//    NORMAL(3);

//    private int name;
//
//    private RoleEnum(int name) {
//        this.name = name;
//    }
//
//    public int getValue() {
//        return name;
//    }
}
