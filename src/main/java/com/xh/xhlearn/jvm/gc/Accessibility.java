package com.xh.xhlearn.jvm.gc;


import java.util.ArrayList;
import java.util.List;

/**
 * 可达性分析( 或 根搜索算法 追踪性垃圾收集)
 *
 * 相对于引用计数算法而言 可达性分析算法不仅同样具备实现简单和执行高效特点
 * 更重要的是该算法可以有效的解决在引用计数算法中循环引用的问题 防止内存泄漏的发生
 *
 * 相较于引用计数算法 这里的可达性分析就是java c#选择的 这种类型的垃圾收集通常也叫做 追踪性垃圾收集 (tracing garbage collection)
 *
 *
 * 所谓 gc roots根集合就是一组必须活跃的引用
 *
 * 基本思路：
 *   可达性分析算法是以根对象集合   gc roots为起始点 按照从上至下的方式搜索呗根对象集合所连接的目标对象是否可达
 *   使用可达性分析算法后 内存中的存活对象都会被对象集合直接或间接连接着 搜索走过的路径称为引用链 reference chain
 *   如果目标对象没有任何引用链相连 则是不可达的 就意味着该对象已经死亡 可以标记为垃圾对象
 *
 *   在可达性分析算法中  只有能被根对象集合直接或间接连接的对象才是存活对象
 *
 */


public class Accessibility {


    /**
     *   GC Roots
     *    虚拟机栈中引用对象：
     *      各个线程被调用的方法中使用到的参数  局部变量等
     *    本地方法栈内 jni (通常说的本地方法)引用的对象
     *    方法区中 类静态属性引用的对象
     *      比如 java类的引用类型静态变量
     *    方法区中常量引用的对象
     *     字符串常量池里的引用
     *     所有被同步锁synchronized持有对象
     *      java虚拟机内部的引用
     *         基本数据类型对象的class对象 一些常驻的异常对象
     *
     *
     */



    private String name;

    private String parent;

    private List<Accessibility> chialers;


    public Accessibility(String name , String parent){
        this.name = name;
        this.parent = parent;
    }
    public static void main(String[] args) {

        List<Accessibility> roots = new ArrayList<>();

        Accessibility A = new Accessibility("A" , null);
        List<Accessibility> As = new ArrayList<>();
        As.add(new Accessibility("A-1" , "A"));
        As.add(new Accessibility("A-2", "A"));
        A.setChialers(As);
        roots.add(A);
        Accessibility B = new Accessibility("B", null);
        List<Accessibility> Bs = new ArrayList<>();
        Bs.add(new Accessibility("B-1", "B"));
        Bs.add(new Accessibility("B-2","B"));
        B.setChialers(Bs);
        roots.add(B);

        recurison(roots);
    }



    private static void  recurison(List<Accessibility> roots){


        /**
         * A
         * A-1
         * A-2
         * B
         * B-1
         * B-2
         *
         */
        for (Accessibility s : roots) {
            System.out.println(s.parent + "--"+ s.getName());
            if (s.getChialers() != null ) {
                recurison(s.getChialers());
            }
        }
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Accessibility> getChialers() {
        return chialers;
    }

    public void setChialers(List<Accessibility> chialers) {
        this.chialers = chialers;
    }


}
