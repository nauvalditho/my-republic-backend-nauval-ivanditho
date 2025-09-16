package com.myrepublic.backend.trial.testcase2;

public class TestCase2 {
    public String formatMacAddress(String line) {
        String[] parts = line.split(",");
        String serial = parts[0];
        String mac = parts[1];

        String formattedMac = mac.replaceAll("..(?!$)", "$0:");

        return serial + "," + formattedMac;
    }
}
