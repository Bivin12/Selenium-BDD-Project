package resources;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class LoadProperties {

    public static void properties(String fileName) {

        try {
            FileInputStream fis = new FileInputStream(new File(System.getProperty("user.dir")) + fileName);
            Properties prop = new Properties();
            prop.load(fis);
            Constant.userOneProd = prop.getProperty("userOneProd");
            Constant.passOneProd = prop.getProperty("passOneProd");
            Constant.userTwoProd = prop.getProperty("userTwoProd");
            Constant.passTwoProd = prop.getProperty("passTwoProd");
            Constant.userThreeProd = prop.getProperty("userThreeProd");
            Constant.passThreeProd = prop.getProperty("passThreeProd");
            Constant.userFourProd = prop.getProperty("userFourProd");
            Constant.passFourProd = prop.getProperty("passFourProd");
            Constant.userFiveProd = prop.getProperty("userFiveProd");
            Constant.passFiveProd = prop.getProperty("passFiveProd");
            Constant.userSixProd = prop.getProperty("userSixProd");
            Constant.passSixProd = prop.getProperty("passSixProd");
            Constant.userSevenProd = prop.getProperty("userSevenProd");
            Constant.passSevenProd = prop.getProperty("passSevenProd");
            Constant.userEightProd = prop.getProperty("userEightProd");
            Constant.passEightProd = prop.getProperty("passEightProd");
            Constant.userNineProd = prop.getProperty("userNineProd");
            Constant.passNineProd = prop.getProperty("passNineProd");
            Constant.userTenProd = prop.getProperty("userTenProd");
            Constant.passTenProd = prop.getProperty("passTenProd");
            Constant.userDev = prop.getProperty("userDev");
            Constant.passDev = prop.getProperty("passDev");
            Constant.userDev1 = prop.getProperty("userDev1");
            Constant.passDev1 = prop.getProperty("passDev1");
            Constant.userDev2 = prop.getProperty("userDev2");
            Constant.passDev2= prop.getProperty("passDev2");
            Constant.userDev3= prop.getProperty("userDev3");
            Constant.passDev3= prop.getProperty("passDev3");
            Constant.userDev4= prop.getProperty("userDev4");
            Constant.passDev4= prop.getProperty("passDev4");
            Constant.location = prop.getProperty("locations");
            Constant.userTech = prop.getProperty("userTech");
            Constant.passTech = prop.getProperty("passTech");
            Constant.userSite = prop.getProperty("userSite");
            Constant.passSite = prop.getProperty("passSite");
            Constant.userLiveCustom = prop.getProperty("userLiveCustom");
            Constant.passLiveCustom = prop.getProperty("passLiveCustom");
            Constant.userTechCustom = prop.getProperty("userTechCustom");
            Constant.passTechCustom = prop.getProperty("passTechCustom");
            Constant.userSiteCustom = prop.getProperty("userSiteCustom");
            Constant.passSiteCustom = prop.getProperty("passSiteCustom");
            Constant.passSiteCustom = prop.getProperty("passSiteCustom");
            Constant.userLogs = prop.getProperty("userLogs");
            Constant.passLogs = prop.getProperty("passLogs");
            Constant.userProdLogs = prop.getProperty("userProdLogs");
            Constant.passProdLogs = prop.getProperty("passProdLogs");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}