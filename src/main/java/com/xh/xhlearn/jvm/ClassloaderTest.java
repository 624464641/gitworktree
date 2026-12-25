package com.xh.xhlearn.jvm;

import java.security.Provider;
import java.util.Set;
import java.util.stream.Collectors;

public class ClassloaderTest extends ClassLoader {


    protected Class<?> findClass(String name) throws ClassNotFoundException {

        return null;
    }


    public static void main(String[] args) {
        // 应用类加载器
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        System.out.println(systemClassLoader);//jdk.internal.loader.ClassLoaders$AppClassLoader@63947c6b
        ClassLoader systemClassLoaderParent = systemClassLoader.getParent();
        System.out.println(systemClassLoaderParent); //jdk.internal.loader.ClassLoaders$PlatformClassLoader@3d494fbf
        ClassLoader parent = systemClassLoaderParent.getParent();
        System.out.println(parent);

        ClassLoader classLoader = ClassloaderTest.class.getClassLoader();
        System.out.println(classLoader);
        // 引导类加载器
        ClassLoader classLoader1 = String.class.getClassLoader();
        System.out.println(classLoader1);


        ClassLoader platformClassLoader = ClassLoader.getPlatformClassLoader();

        Set<String> collect = ModuleLayer.boot().modules().stream().filter(val -> val.getClassLoader() == platformClassLoader)
                .map(Module::getName)
                .collect(Collectors.toSet());
        collect.forEach(System.out::println);


        ClassLoader classLoader2 = Provider.class.getClassLoader();
        System.out.println(classLoader2);




    }
}
