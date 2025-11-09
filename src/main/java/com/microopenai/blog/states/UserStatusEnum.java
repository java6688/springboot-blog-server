package com.microopenai.blog.states;

public enum UserStatusEnum {
    DISABLED {
        public String label() {
            return  "用户已禁用";
        }
        public int value() {
            return 0;
        }
    },
    NORMAL {
        public String label() {
            return  "用户正常";
        }
        public int value() {
            return 1;
        }
    };
    public abstract String label();//定义抽象方法
    public abstract int value();//定义抽象方法
}
