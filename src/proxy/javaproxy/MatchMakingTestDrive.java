package proxy.javaproxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.HashMap;

public class MatchMakingTestDrive {
    HashMap<String, Person> datingDB = new HashMap<String, Person>();

    public static void main(String[] args) {
        MatchMakingTestDrive test = new MatchMakingTestDrive();
        test.drive();
    }

    public MatchMakingTestDrive() {
        initializeDatabase();
    }

    public void drive() {
        Person joe = getPersonFromDatabase("ジョー・ジャバビーン");
        Person ownerProxy = getOwnerProxy(joe);
        System.out.println("名前は" + ownerProxy.getName());
        ownerProxy.setInterests("ボーリング，囲碁");
        System.out.println("所有者プロキシから趣味を設定");
        try {
            ownerProxy.setGeekRating(10);
        } catch (Exception e) {
            System.out.println("所有者プロキシからギーク度を設定できません");
        }
        System.out.println("ギーク度は" + ownerProxy.getGeekRating());

        Person nonOwnerProxy = getNonOwnerProxy(joe);
        System.out.println("名前は" + nonOwnerProxy.getName());
        try {
            nonOwnerProxy.setInterests("ボーリング，囲碁");
        } catch (Exception e) {
            System.out.println("非所有者プロキシからは趣味を設定できません");
        }
        nonOwnerProxy.setGeekRating(3);
        System.out.println("非所有者プロキシからギーク度を設定");
        System.out.println("ギーク度は" + nonOwnerProxy.getGeekRating());
    }

    private Person getOwnerProxy(Person person) {
        return (Person) Proxy.newProxyInstance(
                person.getClass().getClassLoader(),
                person.getClass().getInterfaces(),
                new OwnerInvocationHnandler(person));
    }

    private Person getNonOwnerProxy(Person person) {
        return (Person) Proxy.newProxyInstance(
                person.getClass().getClassLoader(),
                person.getClass().getInterfaces(),
                new NonOwnerInvocationHandler(person));
    }

    private Person getPersonFromDatabase(String name) {
        return (Person) datingDB.get(name);
    }

    private Person getProxy(InvocationHandler handler, Person person) {
        return (Person) Proxy.newProxyInstance(
                person.getClass().getClassLoader(),
                person.getClass().getInterfaces(),
                handler);
    }

    private void initializeDatabase() {
        Person joe = new PersonImpl();
        joe.setName("ジョー・ジャバビーン");
        joe.setInterests("車，コンピュータ，音楽");
        joe.setGeekRating(7);
        datingDB.put(joe.getName(), joe);

        Person kelly = new PersonImpl();
        kelly.setName("ケリー・クロージャー");
        kelly.setInterests("イーベイ，映画，音楽");
        kelly.setGeekRating(6);
        datingDB.put(kelly.getName(), kelly);
    }
}
