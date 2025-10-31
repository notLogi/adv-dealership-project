package com.pluralsight.dealership;

import com.pluralsight.dealership.UserInterface;

public class Main {
    public static void main(String[] args) {
        UserInterface UI = new UserInterface();
        UI.display();
        DealershipFileManager dfm = new DealershipFileManager();
        Dealership dealer = dfm.getDealership();
    }
}
