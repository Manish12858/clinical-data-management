package com.manish.clinicalsapi.util;

import com.manish.clinicalsapi.model.ClinicalData;

import java.util.List;

public class BMICalculator {
    public static void calculateBMI(ClinicalData eachEntry, List<ClinicalData> newList) {
        if (eachEntry.getComponentName().equals("hw")) {
            String[] hw = eachEntry.getComponentValue().split("/");

            if (hw.length > 1) {
                float height = Float.parseFloat(hw[0]) * 0.4536F;
                float bmi = Float.parseFloat(hw[1]) / (height * height);
                ClinicalData bmiData = new ClinicalData();
                bmiData.setComponentName("bmi");
                bmiData.setComponentValue(String.valueOf(bmi));
                newList.add(bmiData);  //  SAFE
            }
        }
    }
}
