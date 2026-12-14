package com.dental.website.cases;

import lombok.Getter;

@Getter
public enum CaseCategory {
    APARAT_METALIC("Aparat dentar metalic"),
    APARAT_CERAMIC("Aparat dentar ceramic"),
    APARAT_SAFIR("Aparat dentar safir"),
    APARAT_AUTOLIGATURANT("Aparat autoligaturant"),
    APARAT_LINGUAL("Aparat lingual"),
    ALIGNIERE("Aligniere transparente"),
    APARAT_MOBIL("Aparat mobil"),
    ORTOPEDIE_DENTO_FACIALA("Ortopedie dento-facială"),
    ALTE_TRATAMENTE("Alte tratamente");

    private final String displayName;

    CaseCategory(String displayName){
        this.displayName = displayName;
    }
}
