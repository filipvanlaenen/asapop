package net.filipvanlaenen.asapop.yaml.scrapeconfiguration;

public class DefinedAlliance {
    private String[] componentKeys;
    private String allianceKey;

    public String[] getComponentKeys() {
        return componentKeys;
    }

    public String getAllianceKey() {
        return allianceKey;
    }

    public void setComponentKeys(final String[] componentKeys) {
        this.componentKeys = componentKeys;
    }

    public void setAllianceKey(final String allianceKey) {
        this.allianceKey = allianceKey;
    }
}
