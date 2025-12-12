package net.kham.proxy;

import net.kham.proxy.Client;
import net.kham.proxy.ProxyCash;
import net.kham.proxy.SecuredProxy;
import net.kham.proxy.IService;
import net.kham.proxy.ServiceImpl;

/**
 * @author kham
 **///TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        IService cash = new ProxyCash();
        var securedProxy = new SecuredProxy();
        securedProxy.setTarget(cash);
        securedProxy.setPassword("1234");
        Client client = new Client();
        client.setService(securedProxy);
        System.out.println("Res="+client.perform(23));
        System.out.println("Res="+client.perform(23));
        System.out.println("Res="+client.perform(25));
        System.out.println("Res="+client.perform(23));
    }
}



