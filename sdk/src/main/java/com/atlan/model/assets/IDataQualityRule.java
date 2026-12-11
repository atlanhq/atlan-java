/* SPDX-License-Identifier: Apache-2.0
   Copyright 2023 Atlan Pte. Ltd. */
package com.atlan.model.assets;

import com.atlan.model.enums.AssetDQRunStatus;
import com.atlan.model.enums.AtlanAnnouncementType;
import com.atlan.model.enums.AtlanConnectorType;
import com.atlan.model.enums.AtlanIcon;
import com.atlan.model.enums.AtlanStatus;
import com.atlan.model.enums.CertificateStatus;
import com.atlan.model.enums.DataQualityDimension;
import com.atlan.model.enums.DataQualityResult;
import com.atlan.model.enums.DataQualityRuleADStatus;
import com.atlan.model.enums.DataQualityRuleAlertPriority;
import com.atlan.model.enums.DataQualityRuleCustomSQLReturnType;
import com.atlan.model.enums.DataQualityRuleStatus;
import com.atlan.model.enums.DataQualityScheduleType;
import com.atlan.model.enums.DataQualitySourceSyncStatus;
import com.atlan.model.enums.SourceCostUnitType;
import com.atlan.model.fields.BooleanField;
import com.atlan.model.fields.KeywordField;
import com.atlan.model.fields.NumericField;
import com.atlan.model.fields.RelationField;
import com.atlan.model.relations.RelationshipAttributes;
import com.atlan.model.relations.UniqueAttributes;
import com.atlan.model.structs.AssetExternalDQMetadata;
import com.atlan.model.structs.AssetGCPDataplexMetadata;
import com.atlan.model.structs.AssetSmusMetadataFormDetails;
import com.atlan.model.structs.AssetSummaryProvider;
import com.atlan.model.structs.DataQualityRuleConfigArguments;
import com.atlan.model.structs.PopularityInsights;
import com.atlan.model.structs.StarredDetails;
import com.atlan.serde.AssetDeserializer;
import com.atlan.serde.AssetSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import javax.annotation.processing.Generated;

/**
 * Class to define a rule for the given asset in Atlan.
 */
@Generated(value = "com.atlan.generators.ModelGeneratorV2")
@JsonSerialize(using = AssetSerializer.class)
@JsonDeserialize(using = AssetDeserializer.class)
public interface IDataQualityRule {

    public static final String TYPE_NAME = "DataQualityRule";

    /** Anomaly detection lifecycle status for this rule. */
    KeywordField DQ_RULE_AD_STATUS = new KeywordField("dqRuleADStatus", "dqRuleADStatus");

    /** Default priority level for alerts involving this rule. */
    KeywordField DQ_RULE_ALERT_PRIORITY = new KeywordField("dqRuleAlertPriority", "dqRuleAlertPriority");

    /** Base column attached to this rule. */
    RelationField DQ_RULE_BASE_COLUMN = new RelationField("dqRuleBaseColumn");

    /** Base column qualified name that attached to this rule. */
    KeywordField DQ_RULE_BASE_COLUMN_QUALIFIED_NAME =
            new KeywordField("dqRuleBaseColumnQualifiedName", "dqRuleBaseColumnQualifiedName");

    /** Base dataset attached to this rule. */
    RelationField DQ_RULE_BASE_DATASET = new RelationField("dqRuleBaseDataset");

    /** Base dataset qualified name that attached to this rule. */
    KeywordField DQ_RULE_BASE_DATASET_QUALIFIED_NAME =
            new KeywordField("dqRuleBaseDatasetQualifiedName", "dqRuleBaseDatasetQualifiedName");

    /** Json string of the rule config that contains the rule definitions. */
    KeywordField DQ_RULE_CONFIG_ARGUMENTS = new KeywordField("dqRuleConfigArguments", "dqRuleConfigArguments");

    /** SQL code for custom SQL rules. */
    KeywordField DQ_RULE_CUSTOM_SQL = new KeywordField("dqRuleCustomSQL", "dqRuleCustomSQL");

    /** Type of result returned by the custom SQL (number of rows or numeric value). */
    KeywordField DQ_RULE_CUSTOM_SQL_RETURN_TYPE =
            new KeywordField("dqRuleCustomSQLReturnType", "dqRuleCustomSQLReturnType");

    /** Dimension of the data quality rule. */
    KeywordField DQ_RULE_DIMENSION = new KeywordField("dqRuleDimension", "dqRuleDimension");

    /** SQL query used to retrieve failed rows. */
    KeywordField DQ_RULE_FAILED_ROWS_SQL = new KeywordField("dqRuleFailedRowsSQL", "dqRuleFailedRowsSQL");

    /** Last result metrics value of the rule. */
    KeywordField DQ_RULE_LATEST_METRIC_VALUE = new KeywordField("dqRuleLatestMetricValue", "dqRuleLatestMetricValue");

    /** Time (epoch) at which the latest metric value was evaluated in the source. */
    NumericField DQ_RULE_LATEST_METRIC_VALUE_COMPUTED_AT =
            new NumericField("dqRuleLatestMetricValueComputedAt", "dqRuleLatestMetricValueComputedAt");

    /** Latest result of the rule. */
    KeywordField DQ_RULE_LATEST_RESULT = new KeywordField("dqRuleLatestResult", "dqRuleLatestResult");

    /** Time (epoch) at which the latest rule result was evaluated. */
    NumericField DQ_RULE_LATEST_RESULT_COMPUTED_AT =
            new NumericField("dqRuleLatestResultComputedAt", "dqRuleLatestResultComputedAt");

    /** JSON string with anomaly detection result details (forecast, upper_bound, lower_bound, is_anomaly) from Snowflake AD. */
    KeywordField DQ_RULE_LATEST_RESULT_DETAILS =
            new KeywordField("dqRuleLatestResultDetails", "dqRuleLatestResultDetails");

    /** Time (epoch) at which the latest rule result was fetched. */
    NumericField DQ_RULE_LATEST_RESULT_FETCHED_AT =
            new NumericField("dqRuleLatestResultFetchedAt", "dqRuleLatestResultFetchedAt");

    /** Why the latest run errored out, as the source reported it. Set only when ruleLatestResult is "ERROR". */
    KeywordField DQ_RULE_LATEST_RUN_ERROR_MESSAGE =
            new KeywordField("dqRuleLatestRunErrorMessage", "dqRuleLatestRunErrorMessage");

    /** Total number of rows that the rule's last run evaluated. */
    NumericField DQ_RULE_LATEST_TOTAL_ROWS_EVALUATED =
            new NumericField("dqRuleLatestTotalRowsEvaluated", "dqRuleLatestTotalRowsEvaluated");

    /** List of unique reference column's qualified names related to this rule. */
    KeywordField DQ_RULE_REFERENCE_COLUMN_QUALIFIED_NAMES =
            new KeywordField("dqRuleReferenceColumnQualifiedNames", "dqRuleReferenceColumnQualifiedNames");

    /** Columns referenced in this rule. */
    RelationField DQ_RULE_REFERENCE_COLUMNS = new RelationField("dqRuleReferenceColumns");

    /** List of unique reference dataset's qualified names related to this rule. */
    KeywordField DQ_RULE_REFERENCE_DATASET_QUALIFIED_NAMES =
            new KeywordField("dqRuleReferenceDatasetQualifiedNames", "dqRuleReferenceDatasetQualifiedNames");

    /** Datasets referenced in this rule. */
    RelationField DQ_RULE_REFERENCE_DATASETS = new RelationField("dqRuleReferenceDatasets");

    /** Whether row scope filtering is enabled for this data quality rule (true) or not (false). */
    BooleanField DQ_RULE_ROW_SCOPE_FILTERING_ENABLED =
            new BooleanField("dqRuleRowScopeFilteringEnabled", "dqRuleRowScopeFilteringEnabled");

    /** Error code in the case of state being "failure". */
    KeywordField DQ_RULE_SOURCE_SYNC_ERROR_CODE =
            new KeywordField("dqRuleSourceSyncErrorCode", "dqRuleSourceSyncErrorCode");

    /** Error message in the case of state being "error". */
    KeywordField DQ_RULE_SOURCE_SYNC_ERROR_MESSAGE =
            new KeywordField("dqRuleSourceSyncErrorMessage", "dqRuleSourceSyncErrorMessage");

    /** Raw error message from the source. */
    KeywordField DQ_RULE_SOURCE_SYNC_RAW_ERROR =
            new KeywordField("dqRuleSourceSyncRawError", "dqRuleSourceSyncRawError");

    /** Latest sync status of the rule to the source. */
    KeywordField DQ_RULE_SOURCE_SYNC_STATUS = new KeywordField("dqRuleSourceSyncStatus", "dqRuleSourceSyncStatus");

    /** Time (epoch) at which the rule synced to the source. */
    NumericField DQ_RULE_SOURCE_SYNCED_AT = new NumericField("dqRuleSourceSyncedAt", "dqRuleSourceSyncedAt");

    /** Status of the rule. */
    KeywordField DQ_RULE_STATUS = new KeywordField("dqRuleStatus", "dqRuleStatus");

    /** Template used to create this rule. */
    RelationField DQ_RULE_TEMPLATE = new RelationField("dqRuleTemplate");

    /** Name of the rule template corresponding to the rule. */
    KeywordField DQ_RULE_TEMPLATE_NAME = new KeywordField("dqRuleTemplateName", "dqRuleTemplateName");

    /** List of groups who administer this asset. (This is only used for certain asset types.) */
    SortedSet<String> getAdminGroups();

    /** List of roles who administer this asset. (This is only used for Connection assets.) */
    SortedSet<String> getAdminRoles();

    /** List of users who administer this asset. (This is only used for certain asset types.) */
    SortedSet<String> getAdminUsers();

    /** Detailed message to include in the announcement on this asset. */
    String getAnnouncementMessage();

    /** Brief title for the announcement on this asset. Required when announcementType is specified. */
    String getAnnouncementTitle();

    /** Type of announcement on this asset. */
    AtlanAnnouncementType getAnnouncementType();

    /** Time (epoch) at which the announcement was last updated, in milliseconds. */
    Long getAnnouncementUpdatedAt();

    /** Name of the user who last updated the announcement. */
    String getAnnouncementUpdatedBy();

    /** Checks that run on this asset. */
    default SortedSet<IAnomaloCheck> getAnomaloChecks() {
        return null;
    }

    /** Application owning the Asset. */
    default IApplication getApplication() {
        return null;
    }

    /** ApplicationField owning the Asset. */
    default IApplicationField getApplicationField() {
        return null;
    }

    /** Qualified name of the ApplicationField that contains this asset. */
    String getApplicationFieldQualifiedName();

    /** Qualified name of the Application that contains this asset. */
    String getApplicationQualifiedName();

    /** List of AI-generated aliases for this asset, to aid in search and discovery. */
    SortedSet<String> getAssetAiAlias();

    /** Description of this asset, generated by AI based on the asset's context. Displayed separately in the UI and can be used to overwrite existing descriptions. */
    String getAssetAiGeneratedDescription();

    /** Confidence score of the AI-generated description, ranging from 0.0 to 1.0. */
    Double getAssetAiGeneratedDescriptionConfidence();

    /** Reasoning behind the AI-generated description, explaining how the description was derived from the asset's context. */
    String getAssetAiGeneratedDescriptionReasoning();

    /** Time (epoch) at which the announcement expires, in milliseconds. When set, the announcement will no longer be displayed after this time. */
    Long getAssetAnnouncementExpiredAt();

    /** All associated Anomalo check types. */
    SortedSet<String> getAssetAnomaloAppliedCheckTypes();

    /** Total number of checks present in Anomalo for this asset. */
    Long getAssetAnomaloCheckCount();

    /** Stringified JSON object containing status of all Anomalo checks associated to this asset. */
    String getAssetAnomaloCheckStatuses();

    /** Status of data quality from Anomalo. */
    String getAssetAnomaloDQStatus();

    /** Total number of checks failed in Anomalo for this asset. */
    Long getAssetAnomaloFailedCheckCount();

    /** All associated Anomalo failed check types. */
    SortedSet<String> getAssetAnomaloFailedCheckTypes();

    /** Time (epoch) at which the last check was run via Anomalo. */
    Long getAssetAnomaloLastCheckRunAt();

    /** URL of the source in Anomalo. */
    String getAssetAnomaloSourceUrl();

    /** Cover image to use for this asset in the UI (applicable to only a few asset types). */
    String getAssetCoverImage();

    /** Expectation of data freshness from Source. */
    Long getAssetDQFreshnessExpectation();

    /** Value of data freshness from Source. */
    Long getAssetDQFreshnessValue();

    /** Status of the latest manual DQ run triggered for this asset. */
    AssetDQRunStatus getAssetDQManualRunStatus();

    /** Overall result of all the dq rules. If any one rule failed, then fail else pass. */
    DataQualityResult getAssetDQResult();

    /** Qualified name of the column used for row scope filtering in DQ rules for this asset. */
    String getAssetDQRowScopeFilterColumnQualifiedName();

    /** List of all the dimensions of attached rules. */
    SortedSet<DataQualityDimension> getAssetDQRuleAttachedDimensions();

    /** List of all the types of attached rules. */
    SortedSet<String> getAssetDQRuleAttachedRuleTypes();

    /** Count of failed DQ rules attached to this asset. */
    Long getAssetDQRuleFailedCount();

    /** List of all the dimensions of failed rules. */
    SortedSet<DataQualityDimension> getAssetDQRuleFailedDimensions();

    /** List of all the types of failed rules. */
    SortedSet<String> getAssetDQRuleFailedRuleTypes();

    /** Time (epoch) at which the last dq rule ran. */
    Long getAssetDQRuleLastRunAt();

    /** Count of passed DQ rules attached to this asset. */
    Long getAssetDQRulePassedCount();

    /** List of all the dimensions for which all the rules passed. */
    SortedSet<DataQualityDimension> getAssetDQRulePassedDimensions();

    /** List of all the types of rules for which all the rules passed. */
    SortedSet<String> getAssetDQRulePassedRuleTypes();

    /** Tag for the result of the DQ rules. Eg, rule_pass:completeness:null_count. */
    SortedSet<String> getAssetDQRuleResultTags();

    /** Count of DQ rules attached to this asset. */
    Long getAssetDQRuleTotalCount();

    /** Crontab of the DQ rule that will run at datasource. */
    String getAssetDQScheduleCrontab();

    /** Error code in the case of sync state being "error". */
    String getAssetDQScheduleSourceSyncErrorCode();

    /** Error message in the case of sync state being "error". */
    String getAssetDQScheduleSourceSyncErrorMessage();

    /** Raw error message from the source. */
    String getAssetDQScheduleSourceSyncRawError();

    /** Latest sync status of the schedule to the source. */
    DataQualitySourceSyncStatus getAssetDQScheduleSourceSyncStatus();

    /** Time (epoch) at which the schedule synced to the source. */
    Long getAssetDQScheduleSourceSyncedAt();

    /** Timezone of the DQ rule schedule that will run at datasource */
    String getAssetDQScheduleTimeZone();

    /** Type of schedule of the DQ rule that will run at datasource. */
    DataQualityScheduleType getAssetDQScheduleType();

    /** Name of the account in which this asset exists in dbt. */
    String getAssetDbtAccountName();

    /** Alias of this asset in dbt. */
    String getAssetDbtAlias();

    /** Version of the environment in which this asset is materialized in dbt. */
    String getAssetDbtEnvironmentDbtVersion();

    /** Name of the environment in which this asset is materialized in dbt. */
    String getAssetDbtEnvironmentName();

    /** Time (epoch) at which the job that materialized this asset in dbt last ran, in milliseconds. */
    Long getAssetDbtJobLastRun();

    /** Path in S3 to the artifacts saved from the last run of the job that materialized this asset in dbt. */
    String getAssetDbtJobLastRunArtifactS3Path();

    /** Whether artifacts were saved from the last run of the job that materialized this asset in dbt (true) or not (false). */
    Boolean getAssetDbtJobLastRunArtifactsSaved();

    /** Time (epoch) at which the job that materialized this asset in dbt was last created, in milliseconds. */
    Long getAssetDbtJobLastRunCreatedAt();

    /** Time (epoch) at which the job that materialized this asset in dbt was dequeued, in milliseconds. */
    Long getAssetDbtJobLastRunDequedAt();

    /** Thread ID of the user who executed the last run of the job that materialized this asset in dbt. */
    String getAssetDbtJobLastRunExecutedByThreadId();

    /** Branch in git from which the last run of the job that materialized this asset in dbt ran. */
    String getAssetDbtJobLastRunGitBranch();

    /** SHA hash in git for the last run of the job that materialized this asset in dbt. */
    String getAssetDbtJobLastRunGitSha();

    /** Whether docs were generated from the last run of the job that materialized this asset in dbt (true) or not (false). */
    Boolean getAssetDbtJobLastRunHasDocsGenerated();

    /** Whether sources were generated from the last run of the job that materialized this asset in dbt (true) or not (false). */
    Boolean getAssetDbtJobLastRunHasSourcesGenerated();

    /** Whether notifications were sent from the last run of the job that materialized this asset in dbt (true) or not (false). */
    Boolean getAssetDbtJobLastRunNotificationsSent();

    /** Thread ID of the owner of the last run of the job that materialized this asset in dbt. */
    String getAssetDbtJobLastRunOwnerThreadId();

    /** Total duration the job that materialized this asset in dbt spent being queued. */
    String getAssetDbtJobLastRunQueuedDuration();

    /** Human-readable total duration of the last run of the job that materialized this asset in dbt spend being queued. */
    String getAssetDbtJobLastRunQueuedDurationHumanized();

    /** Run duration of the last run of the job that materialized this asset in dbt. */
    String getAssetDbtJobLastRunRunDuration();

    /** Human-readable run duration of the last run of the job that materialized this asset in dbt. */
    String getAssetDbtJobLastRunRunDurationHumanized();

    /** Time (epoch) at which the job that materialized this asset in dbt was started running, in milliseconds. */
    Long getAssetDbtJobLastRunStartedAt();

    /** Status message of the last run of the job that materialized this asset in dbt. */
    String getAssetDbtJobLastRunStatusMessage();

    /** Total duration of the last run of the job that materialized this asset in dbt. */
    String getAssetDbtJobLastRunTotalDuration();

    /** Human-readable total duration of the last run of the job that materialized this asset in dbt. */
    String getAssetDbtJobLastRunTotalDurationHumanized();

    /** Time (epoch) at which the job that materialized this asset in dbt was last updated, in milliseconds. */
    Long getAssetDbtJobLastRunUpdatedAt();

    /** URL of the last run of the job that materialized this asset in dbt. */
    String getAssetDbtJobLastRunUrl();

    /** Name of the job that materialized this asset in dbt. */
    String getAssetDbtJobName();

    /** Time (epoch) when the next run of the job that materializes this asset in dbt is scheduled. */
    Long getAssetDbtJobNextRun();

    /** Human-readable time when the next run of the job that materializes this asset in dbt is scheduled. */
    String getAssetDbtJobNextRunHumanized();

    /** Schedule of the job that materialized this asset in dbt. */
    String getAssetDbtJobSchedule();

    /** Human-readable cron schedule of the job that materialized this asset in dbt. */
    String getAssetDbtJobScheduleCronHumanized();

    /** Status of the job that materialized this asset in dbt. */
    String getAssetDbtJobStatus();

    /** Metadata for this asset in dbt, specifically everything under the 'meta' key in the dbt object. */
    String getAssetDbtMeta();

    /** Name of the package in which this asset exists in dbt. */
    String getAssetDbtPackageName();

    /** Name of the project in which this asset exists in dbt. */
    String getAssetDbtProjectName();

    /** URL of the semantic layer proxy for this asset in dbt. */
    String getAssetDbtSemanticLayerProxyUrl();

    /** Freshness criteria for the source of this asset in dbt. */
    String getAssetDbtSourceFreshnessCriteria();

    /** List of tags attached to this asset in dbt. */
    SortedSet<String> getAssetDbtTags();

    /** All associated dbt test statuses. */
    String getAssetDbtTestStatus();

    /** Unique identifier of this asset in dbt. */
    String getAssetDbtUniqueId();

    /** Name of the DBT workflow in Atlan that last updated the asset. */
    String getAssetDbtWorkflowLastUpdated();

    /** DQ metadata captured for asset from external DQ tool(s). */
    Map<String, AssetExternalDQMetadata> getAssetExternalDQMetadataDetails();

    /** Single asset-level DQ score (0–100). Populated natively by tools that provide one. */
    Double getAssetExternalDQScoreValue();

    /** List of mean scores across all runs for each DQ test. */
    SortedSet<Double> getAssetExternalDQTestAvgScores();

    /** Ordered list of DQ test/scan names on this asset. Positionally aligned with the score metrics. */
    SortedSet<String> getAssetExternalDQTestEntities();

    /** List of scores of the most recent run for each DQ test. */
    SortedSet<Double> getAssetExternalDQTestLatestScores();

    /** List of minimum (floor) score across all runs for each DQ test. */
    SortedSet<Double> getAssetExternalDQTestMinScores();

    /** List of field key-values associated with all Aspects linked to this asset. */
    SortedSet<String> getAssetGCPDataplexAspectFieldList();

    /** List of names of all Aspects linked to this asset. */
    SortedSet<String> getAssetGCPDataplexAspectList();

    /** Metrics captured by GCP Dataplex for objects associated with GCP services. */
    AssetGCPDataplexMetadata getAssetGCPDataplexMetadataDetails();

    /** Whether this asset has an AI-generated readme. */
    Boolean getAssetHasAiReadme();

    /** Name of the icon to use for this asset. (Only applies to glossaries, currently.) */
    AtlanIcon getAssetIcon();

    /** The type of request form on Immuta applicable for the asset. */
    String getAssetImmutaRequestType();

    /** URL of the request form on Immuta relevant to the asset. */
    String getAssetImmutaRequestUrl();

    /** Internal Popularity score for this asset. */
    Double getAssetInternalPopularityScore();

    /** Identity of the agent that creates and maintains this asset — a connection qualified name, an application name, or any other opaque token that agent chooses. Written by that agent on create, never supplied by a source, and stable for the life of the asset. Compared only for equality; never parsed or resolved. */
    String getAssetManagedBy();

    /** List of unique Monte Carlo alert names attached to this asset. */
    SortedSet<String> getAssetMcAlertQualifiedNames();

    /** List of Monte Carlo incident names attached to this asset. */
    SortedSet<String> getAssetMcIncidentNames();

    /** List of Monte Carlo incident priorities associated with this asset. */
    SortedSet<String> getAssetMcIncidentPriorities();

    /** List of unique Monte Carlo incident names attached to this asset. */
    SortedSet<String> getAssetMcIncidentQualifiedNames();

    /** List of Monte Carlo incident severities associated with this asset. */
    SortedSet<String> getAssetMcIncidentSeverities();

    /** List of Monte Carlo incident states associated with this asset. */
    SortedSet<String> getAssetMcIncidentStates();

    /** List of Monte Carlo incident sub-types associated with this asset. */
    SortedSet<String> getAssetMcIncidentSubTypes();

    /** List of Monte Carlo incident types associated with this asset. */
    SortedSet<String> getAssetMcIncidentTypes();

    /** Tracks whether this asset is monitored by MC or not */
    Boolean getAssetMcIsMonitored();

    /** Time (epoch) at which this asset was last synced from Monte Carlo. */
    Long getAssetMcLastSyncRunAt();

    /** List of Monte Carlo monitor names attached to this asset. */
    SortedSet<String> getAssetMcMonitorNames();

    /** List of unique Monte Carlo monitor names attached to this asset. */
    SortedSet<String> getAssetMcMonitorQualifiedNames();

    /** Schedules of all associated Monte Carlo monitors. */
    SortedSet<String> getAssetMcMonitorScheduleTypes();

    /** Statuses of all associated Monte Carlo monitors. */
    SortedSet<String> getAssetMcMonitorStatuses();

    /** Types of all associated Monte Carlo monitors. */
    SortedSet<String> getAssetMcMonitorTypes();

    /** Count of policies inside the asset */
    Long getAssetPoliciesCount();

    /** Array of policy ids governing this asset */
    SortedSet<String> getAssetPolicyGUIDs();

    /** Array of asset ids that equivalent to this asset. */
    SortedSet<String> getAssetRedirectGUIDs();

    /** AWS SMUS Asset MetadataForm details */
    List<AssetSmusMetadataFormDetails> getAssetSmusMetadataFormDetails();

    /** List of AWS SMUS MetadataForm Key:Value Details. This is mainly used for filtering purpose. */
    SortedSet<String> getAssetSmusMetadataFormKeyValueDetails();

    /** List of AWS SMUS MetadataForm Names. This is mainly used for filtering purpose. */
    SortedSet<String> getAssetSmusMetadataFormNames();

    /** Number of checks done via Soda. */
    Long getAssetSodaCheckCount();

    /** All associated Soda check statuses. */
    String getAssetSodaCheckStatuses();

    /** Status of data quality from Soda. */
    String getAssetSodaDQStatus();

    /** TBC */
    Long getAssetSodaLastScanAt();

    /** TBC */
    Long getAssetSodaLastSyncRunAt();

    /** TBC */
    String getAssetSodaSourceURL();

    /** Unique identifier for this asset in the system from which it was sourced. */
    String getAssetSourceId();

    /** Readme of this asset, as extracted from source. If present, this will be used for the readme in user interface. */
    String getAssetSourceReadme();

    /** Name of the space that contains this asset. */
    String getAssetSpaceName();

    /** Unique name of the space that contains this asset. */
    String getAssetSpaceQualifiedName();

    /** Provider-defined summary of this asset as a JSON-stringified object. Display-only; the rendered shape is provider-specific. */
    String getAssetSummary();

    /** Flattened tokens for section-scoped filtering on assetSummary. Each token is shaped as 'section|||name|||count'. */
    SortedSet<String> getAssetSummaryFilterTokens();

    /** Metadata about the provider of this asset's summary. */
    AssetSummaryProvider getAssetSummaryProvider();

    /** List of tags attached to this asset. */
    SortedSet<String> getAssetTags();

    /** Color (in hexadecimal RGB) to use to represent this asset. */
    String getAssetThemeHex();

    /** Name to use for this type of asset, as a subtype of the actual typeName. */
    String getAssetUserDefinedType();

    /** Glossary terms that are linked to this asset. */
    default SortedSet<IGlossaryTerm> getAssignedTerms() {
        return null;
    }

    /** Unique identifier of the dataset this asset belongs to. */
    String getCatalogDatasetGuid();

    /** Status of this asset's certification. */
    CertificateStatus getCertificateStatus();

    /** Human-readable descriptive message used to provide further detail to certificateStatus. */
    String getCertificateStatusMessage();

    /** Time (epoch) at which the certification was last updated, in milliseconds. */
    Long getCertificateUpdatedAt();

    /** Name of the user who last updated the certification of this asset. */
    String getCertificateUpdatedBy();

    /** Simple name of the connection through which this asset is accessible. */
    String getConnectionName();

    /** Unique name of the connection through which this asset is accessible. */
    String getConnectionQualifiedName();

    /** Type of the connector through which this asset is accessible. */
    String getConnectorName();

    /** Latest version of the data contract (in any status) for this asset. */
    default IDataContract getDataContractLatest() {
        return null;
    }

    /** Latest certified version of the data contract for this asset. */
    default IDataContract getDataContractLatestCertified() {
        return null;
    }

    /** Unique name of this asset in dbt. */
    String getDbtQualifiedName();

    /** Description of this asset, for example as crawled from a source. Fallback for display purposes, if userDescription is empty. */
    String getDescription();

    /** Human-readable name of this asset used for display purposes (in user interface). */
    String getDisplayName();

    /** Array of domain guids linked to this asset */
    SortedSet<String> getDomainGUIDs();

    /** Rules that are applied on this dataset. */
    default SortedSet<IDataQualityRule> getDqBaseDatasetRules() {
        return null;
    }

    /** Whether this data quality is part of contract (true) or not (false). */
    Boolean getDqIsPartOfContract();

    /** Rules where this dataset is referenced. */
    default SortedSet<IDataQualityRule> getDqReferenceDatasetRules() {
        return null;
    }

    /** Anomaly detection lifecycle status for this rule. */
    DataQualityRuleADStatus getDqRuleADStatus();

    /** Default priority level for alerts involving this rule. */
    DataQualityRuleAlertPriority getDqRuleAlertPriority();

    /** Base column attached to this rule. */
    default IColumn getDqRuleBaseColumn() {
        return null;
    }

    /** Base column qualified name that attached to this rule. */
    String getDqRuleBaseColumnQualifiedName();

    /** Base dataset attached to this rule. */
    default IAsset getDqRuleBaseDataset() {
        return null;
    }

    /** Base dataset qualified name that attached to this rule. */
    String getDqRuleBaseDatasetQualifiedName();

    /** Json string of the rule config that contains the rule definitions. */
    DataQualityRuleConfigArguments getDqRuleConfigArguments();

    /** SQL code for custom SQL rules. */
    String getDqRuleCustomSQL();

    /** Type of result returned by the custom SQL (number of rows or numeric value). */
    DataQualityRuleCustomSQLReturnType getDqRuleCustomSQLReturnType();

    /** Dimension of the data quality rule. */
    DataQualityDimension getDqRuleDimension();

    /** SQL query used to retrieve failed rows. */
    String getDqRuleFailedRowsSQL();

    /** Last result metrics value of the rule. */
    String getDqRuleLatestMetricValue();

    /** Time (epoch) at which the latest metric value was evaluated in the source. */
    Long getDqRuleLatestMetricValueComputedAt();

    /** Latest result of the rule. */
    DataQualityResult getDqRuleLatestResult();

    /** Time (epoch) at which the latest rule result was evaluated. */
    Long getDqRuleLatestResultComputedAt();

    /** JSON string with anomaly detection result details (forecast, upper_bound, lower_bound, is_anomaly) from Snowflake AD. */
    String getDqRuleLatestResultDetails();

    /** Time (epoch) at which the latest rule result was fetched. */
    Long getDqRuleLatestResultFetchedAt();

    /** Why the latest run errored out, as the source reported it. Set only when ruleLatestResult is "ERROR". */
    String getDqRuleLatestRunErrorMessage();

    /** Total number of rows that the rule's last run evaluated. */
    Long getDqRuleLatestTotalRowsEvaluated();

    /** List of unique reference column's qualified names related to this rule. */
    SortedSet<String> getDqRuleReferenceColumnQualifiedNames();

    /** Columns referenced in this rule. */
    default SortedSet<IColumn> getDqRuleReferenceColumns() {
        return null;
    }

    /** List of unique reference dataset's qualified names related to this rule. */
    SortedSet<String> getDqRuleReferenceDatasetQualifiedNames();

    /** Datasets referenced in this rule. */
    default SortedSet<IAsset> getDqRuleReferenceDatasets() {
        return null;
    }

    /** Whether row scope filtering is enabled for this data quality rule (true) or not (false). */
    Boolean getDqRuleRowScopeFilteringEnabled();

    /** Error code in the case of state being "failure". */
    String getDqRuleSourceSyncErrorCode();

    /** Error message in the case of state being "error". */
    String getDqRuleSourceSyncErrorMessage();

    /** Raw error message from the source. */
    String getDqRuleSourceSyncRawError();

    /** Latest sync status of the rule to the source. */
    DataQualitySourceSyncStatus getDqRuleSourceSyncStatus();

    /** Time (epoch) at which the rule synced to the source. */
    Long getDqRuleSourceSyncedAt();

    /** Status of the rule. */
    DataQualityRuleStatus getDqRuleStatus();

    /** Template used to create this rule. */
    default IDataQualityRuleTemplate getDqRuleTemplate() {
        return null;
    }

    /** Name of the rule template corresponding to the rule. */
    String getDqRuleTemplateName();

    /** TBC */
    default SortedSet<IFile> getFiles() {
        return null;
    }

    /** Whether this asset has contract (true) or not (false). */
    Boolean getHasContract();

    /** Whether this asset has lineage (true) or not (false). */
    Boolean getHasLineage();

    /** Data products for which this asset is an input port. */
    default SortedSet<IDataProduct> getInputPortDataProducts() {
        return null;
    }

    /** Tasks to which this asset provides input. */
    default SortedSet<IAirflowTask> getInputToAirflowTasks() {
        return null;
    }

    /** Processes to which this asset provides input. */
    default SortedSet<ILineageProcess> getInputToProcesses() {
        return null;
    }

    /** TBC */
    default SortedSet<ISparkJob> getInputToSparkJobs() {
        return null;
    }

    /** TBC */
    Boolean getIsAIGenerated();

    /** Whether this asset is discoverable through the UI (true) or not (false). */
    Boolean getIsDiscoverable();

    /** Whether this asset can be edited in the UI (true) or not (false). */
    Boolean getIsEditable();

    /** Indicates this asset is not fully-known, if true. */
    Boolean getIsPartial();

    /** Time (epoch) of the last operation that inserted, updated, or deleted rows, in milliseconds. */
    Long getLastRowChangedAt();

    /** Name of the last run of the crawler that last synchronized this asset. */
    String getLastSyncRun();

    /** Time (epoch) at which this asset was last crawled, in milliseconds. */
    Long getLastSyncRunAt();

    /** Name of the crawler that last synchronized this asset. */
    String getLastSyncWorkflowName();

    /** Custom order for sorting purpose, managed by client */
    String getLexicographicalSortOrder();

    /** Links that are attached to this asset. */
    default SortedSet<ILink> getLinks() {
        return null;
    }

    /** TBC */
    default SortedSet<IMCIncident> getMcIncidents() {
        return null;
    }

    /** Monitors that observe this asset. */
    default SortedSet<IMCMonitor> getMcMonitors() {
        return null;
    }

    /** TBC */
    default SortedSet<IMetric> getMetrics() {
        return null;
    }

    /** Attributes implemented by this asset. */
    default SortedSet<IModelAttribute> getModelImplementedAttributes() {
        return null;
    }

    /** Entities implemented by this asset. */
    default SortedSet<IModelEntity> getModelImplementedEntities() {
        return null;
    }

    /** Name of this asset. Fallback for display purposes, if displayName is empty. */
    String getName();

    /** Array of policy ids non-compliant to this asset */
    SortedSet<String> getNonCompliantAssetPolicyGUIDs();

    /** Tasks from which this asset is output. */
    default SortedSet<IAirflowTask> getOutputFromAirflowTasks() {
        return null;
    }

    /** Processes from which this asset is produced as output. */
    default SortedSet<ILineageProcess> getOutputFromProcesses() {
        return null;
    }

    /** TBC */
    default SortedSet<ISparkJob> getOutputFromSparkJobs() {
        return null;
    }

    /** Data products for which this asset is an output port. */
    default SortedSet<IDataProduct> getOutputPortDataProducts() {
        return null;
    }

    /** Array of product guids which have this asset as outputPort */
    SortedSet<String> getOutputProductGUIDs();

    /** List of groups who own this asset. */
    SortedSet<String> getOwnerGroups();

    /** List of users who own this asset. */
    SortedSet<String> getOwnerUsers();

    /** Partial fields contained in the asset. */
    default SortedSet<IPartialField> getPartialChildFields() {
        return null;
    }

    /** Partial objects contained in the asset. */
    default SortedSet<IPartialObject> getPartialChildObjects() {
        return null;
    }

    /** Popularity score for this asset. */
    Double getPopularityScore();

    /** Array of product guids linked to this asset */
    SortedSet<String> getProductGUIDs();

    /** Unique name for this asset. This is typically a concatenation of the asset's name onto its parent's qualifiedName. This must be unique across all assets of the same type. */
    String getQualifiedName();

    /** README that is linked to this asset. */
    default IReadme getReadme() {
        return null;
    }

    /** URL for sample data for this asset. */
    String getSampleDataUrl();

    /** TBC */
    default SortedSet<ISchemaRegistrySubject> getSchemaRegistrySubjects() {
        return null;
    }

    /** TBC */
    default SortedSet<ISodaCheck> getSodaChecks() {
        return null;
    }

    /** The unit of measure for sourceTotalCost. */
    SourceCostUnitType getSourceCostUnit();

    /** Time (epoch) at which this asset was created in the source system, in milliseconds. */
    Long getSourceCreatedAt();

    /** Name of the user who created this asset, in the source system. */
    String getSourceCreatedBy();

    /** URL to create an embed for a resource (for example, an image of a dashboard) within Atlan. */
    String getSourceEmbedURL();

    /** Timestamp of most recent read operation. */
    Long getSourceLastReadAt();

    /** List of owners of this asset, in the source system. */
    String getSourceOwners();

    /** List of most expensive warehouses with extra insights. */
    List<PopularityInsights> getSourceQueryComputeCostRecords();

    /** List of most expensive warehouse names. */
    SortedSet<String> getSourceQueryComputeCosts();

    /** Total count of all read operations at source. */
    Long getSourceReadCount();

    /** List of the most expensive queries that accessed this asset. */
    List<PopularityInsights> getSourceReadExpensiveQueryRecords();

    /** List of the most popular queries that accessed this asset. */
    List<PopularityInsights> getSourceReadPopularQueryRecords();

    /** Total cost of read queries at source. */
    Double getSourceReadQueryCost();

    /** List of usernames with extra insights for the most recent users who read this asset. */
    List<PopularityInsights> getSourceReadRecentUserRecords();

    /** List of usernames of the most recent users who read this asset. */
    SortedSet<String> getSourceReadRecentUsers();

    /** List of the slowest queries that accessed this asset. */
    List<PopularityInsights> getSourceReadSlowQueryRecords();

    /** List of usernames with extra insights for the users who read this asset the most. */
    List<PopularityInsights> getSourceReadTopUserRecords();

    /** List of usernames of the users who read this asset the most. */
    SortedSet<String> getSourceReadTopUsers();

    /** Total number of unique users that read data from asset. */
    Long getSourceReadUserCount();

    /** Total cost of all operations at source. */
    Double getSourceTotalCost();

    /** URL to the resource within the source application, used to create a button to view this asset in the source application. */
    String getSourceURL();

    /** Time (epoch) at which this asset was last updated in the source system, in milliseconds. */
    Long getSourceUpdatedAt();

    /** Name of the user who last updated this asset, in the source system. */
    String getSourceUpdatedBy();

    /** Users who have starred this asset. */
    SortedSet<String> getStarredBy();

    /** Number of users who have starred this asset. */
    Integer getStarredCount();

    /** List of usernames with extra information of the users who have starred an asset. */
    List<StarredDetails> getStarredDetails();

    /** Subtype of this asset. */
    String getSubType();

    /** Name of the Atlan workspace in which this asset exists. */
    String getTenantId();

    /** TBC */
    default SortedSet<IAsset> getUserDefRelationshipFroms() {
        return null;
    }

    /** TBC */
    default SortedSet<IAsset> getUserDefRelationshipTos() {
        return null;
    }

    /** Description of this asset, as provided by a user. If present, this will be used for the description in user interface. */
    String getUserDescription();

    /** View score for this asset. */
    Double getViewScore();

    /** List of groups who can view assets contained in a collection. (This is only used for certain asset types.) */
    SortedSet<String> getViewerGroups();

    /** List of users who can view assets contained in a collection. (This is only used for certain asset types.) */
    SortedSet<String> getViewerUsers();

    /** URL of an icon to use for this asset. (Only applies to CustomEntity and Fivetran Catalog assets, currently.) */
    String getIconUrl();

    /** Built-in connector type through which this asset is accessible. */
    AtlanConnectorType getConnectorType();

    /** Custom connector type through which this asset is accessible. */
    String getCustomConnectorType();

    /** Name of the type that defines the asset. */
    String getTypeName();

    /** Globally-unique identifier for the asset. */
    String getGuid();

    /** Human-readable name of the asset. */
    String getDisplayText();

    /** Status of the asset (if this is a related asset). */
    String getEntityStatus();

    /** Type of the relationship (if this is a related asset). */
    String getRelationshipType();

    /** Unique identifier of the relationship (when this is a related asset). */
    String getRelationshipGuid();

    /** Status of the relationship (when this is a related asset). */
    AtlanStatus getRelationshipStatus();

    /** Attributes specific to the relationship (unused). */
    RelationshipAttributes getRelationshipAttributes();

    /**
     * Attribute(s) that uniquely identify the asset (when this is a related asset).
     * If the guid is not provided, these must be provided.
     */
    UniqueAttributes getUniqueAttributes();

    /**
     * When true, indicates that this object represents a complete view of the entity.
     * When false, this object is only a reference or some partial view of the entity.
     */
    boolean isComplete();

    /**
     * Indicates whether this object can be used as a valid reference by GUID.
     * @return true if it is a valid GUID reference, false otherwise
     */
    boolean isValidReferenceByGuid();

    /**
     * Indicates whether this object can be used as a valid reference by qualifiedName.
     * @return true if it is a valid qualifiedName reference, false otherwise
     */
    boolean isValidReferenceByQualifiedName();
}
