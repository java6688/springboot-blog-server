package com.microopenai.blog.states;

public enum ArticleStateEnum {
    AUDIT {
        public String label() {
            return  "待发布";
        }
        public int value() {
            return 0;
        }
    },
    PUBLISHED {
        public String label() {
            return  "已发布";
        }
        public int value() {
            return 1;
        }
    };
    public abstract String label();//定义抽象方法
    public abstract int value();//定义抽象方法
}
