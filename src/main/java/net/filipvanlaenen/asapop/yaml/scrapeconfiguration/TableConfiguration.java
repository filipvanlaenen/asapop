package net.filipvanlaenen.asapop.yaml.scrapeconfiguration;

public class TableConfiguration {
    private Aliases[] aliases;
    private ColumnConfiguration[] columns;
    private Aliases[] commissionerAliases;
    private Integer defaultYear;
    private DefinedAlliance[] definedAlliances;
    private String[] excludedPollingFirms;
    private Integer footRows;
    private Boolean firstLineOfResultsOnly;
    private String h2Content;
    private String h3Content;
    private String h4Content;
    private String h5Content;
    private Integer headRows;
    private MappedArea[] mappedAreas;
    private String scope;
    private Integer tableIndex;
    private UnreconciledPoll[] unreconciledPoll;

    public ColumnConfiguration[] getColumns() {
        return columns;
    }

    public Aliases[] getCommissionerAliases() {
        return commissionerAliases;
    }

    public Integer getDefaultYear() {
        return defaultYear;
    }

    public DefinedAlliance[] getDefinedAlliances() {
        return definedAlliances;
    }

    public String[] getExcludedPollingFirms() {
        return excludedPollingFirms;
    }

    public Boolean getFirstLineOfResultsOnly() {
        return firstLineOfResultsOnly;
    }

    public Integer getFootRows() {
        return footRows;
    }

    public String getH2Content() {
        return h2Content;
    }

    public String getH3Content() {
        return h3Content;
    }

    public String getH4Content() {
        return h4Content;
    }

    public String getH5Content() {
        return h5Content;
    }

    public Integer getHeadRows() {
        return headRows;
    }

    public MappedArea[] getMappedAreas() {
        return mappedAreas;
    }

    public Aliases[] getPollingFirmAliases() {
        return aliases;
    }

    public String getScope() {
        return scope;
    }

    public Integer getTableIndex() {
        return tableIndex;
    }

    public UnreconciledPoll[] getUnreconciledPolls() {
        return unreconciledPoll;
    }

    public void setColumns(final ColumnConfiguration[] columns) {
        this.columns = columns;
    }

    public void setCommissionerAliases(final Aliases[] commissionerAliases) {
        this.commissionerAliases = commissionerAliases;
    }

    public void setDefaultYear(final Integer defaultYear) {
        this.defaultYear = defaultYear;
    }

    public void setDefinedAlliances(final DefinedAlliance[] definedAlliances) {
        this.definedAlliances = definedAlliances;
    }

    public void setExcludedPollingFirms(final String[] excludedPollingFirms) {
        this.excludedPollingFirms = excludedPollingFirms;
    }

    public void setFirstLineOfResultsOnly(final Boolean firstLineOfResultsOnly) {
        this.firstLineOfResultsOnly = firstLineOfResultsOnly;
    }

    public void setFootRows(final Integer footRows) {
        this.footRows = footRows;
    }

    public void setH2Content(final String h2Content) {
        this.h2Content = h2Content;
    }

    public void setH3Content(final String h3Content) {
        this.h3Content = h3Content;
    }

    public void setH4Content(final String h4Content) {
        this.h4Content = h4Content;
    }

    public void setH5Content(final String h5Content) {
        this.h5Content = h5Content;
    }

    public void setHeadRows(final Integer headRows) {
        this.headRows = headRows;
    }

    public void setMappedAreas(final MappedArea[] mappedAreas) {
        this.mappedAreas = mappedAreas;
    }

    public void setPollingFirmAliases(final Aliases[] pollingFirmAliases) {
        this.aliases = pollingFirmAliases;
    }

    public void setScope(final String scope) {
        this.scope = scope;
    }

    public void setTableIndex(final Integer tableIndex) {
        this.tableIndex = tableIndex;
    }

    public void setUnreconciledPolls(final UnreconciledPoll[] unreconciledPolls) {
        this.unreconciledPoll = unreconciledPolls;
    }
}
