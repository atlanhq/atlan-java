/* SPDX-License-Identifier: Apache-2.0
   Copyright 2022 Atlan Pte. Ltd. */
package com.atlan.model.assets;

import com.atlan.AtlanClient;
import com.atlan.exception.AtlanException;
import com.atlan.exception.ErrorCode;
import com.atlan.exception.InvalidRequestException;
import com.atlan.exception.NotFoundException;
import com.atlan.model.enums.AtlanAnnouncementType;
import com.atlan.model.enums.CertificateStatus;
import com.atlan.model.fields.AtlanField;
import com.atlan.model.relations.Reference;
import com.atlan.model.relations.UniqueAttributes;
import com.atlan.model.search.FluentSearch;
import com.atlan.util.StringUtils;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.SortedSet;
import java.util.concurrent.ThreadLocalRandom;
import javax.annotation.processing.Generated;
import lombok.*;
import lombok.experimental.SuperBuilder;
import lombok.extern.slf4j.Slf4j;

/**
 * Instance of a segment from Cube in Atlan: a named, reusable boolean filter predicate defined within a cube or view.
 */
@Generated(value = "com.atlan.generators.ModelGeneratorV2")
@Getter
@SuperBuilder(toBuilder = true, builderMethodName = "_internal")
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Slf4j
@SuppressWarnings({"cast", "serial"})
public class CubeDevSegment extends Asset
        implements ICubeDevSegment, ISemanticField, ICubeDev, ISemantic, ICatalog, IAsset, IReferenceable {
    private static final long serialVersionUID = 2L;

    public static final String TYPE_NAME = "CubeDevSegment";

    /** Fixed typeName for CubeDevSegments. */
    @Getter(onMethod_ = {@Override})
    @Builder.Default
    String typeName = TYPE_NAME;

    /** Unique identifier of the dataset this asset belongs to. */
    @Attribute
    String catalogDatasetGuid;

    /** Cube in which this segment is defined. */
    @Attribute
    ICubeDevCube cubeDevCube;

    /** Simple name of the cube in which this asset exists, if its parent is a cube; empty for environments, cubes, views, and members of a view. */
    @Attribute
    String cubeDevCubeName;

    /** Unique name of the cube in which this asset exists, if its parent is a cube; empty for environments, cubes, views, and members of a view. */
    @Attribute
    String cubeDevCubeQualifiedName;

    /** Unique identifier of the Cube Cloud deployment in which this asset exists. */
    @Attribute
    String cubeDevDeploymentId;

    /** Name of the Cube Cloud deployment in which this asset exists. */
    @Attribute
    String cubeDevDeploymentName;

    /** Number of dimensions defined in or exposed by this cube or view; empty for environments, dimensions, measures, and segments. */
    @Attribute
    Long cubeDevDimensionCount;

    /** Git branch name associated with the Cube Cloud environment in which this asset exists. */
    @Attribute
    String cubeDevEnvironmentBranch;

    /** Unique identifier of the Cube Cloud environment within the deployment in which this asset exists. */
    @Attribute
    String cubeDevEnvironmentId;

    /** Simple name of the Cube environment in which this asset exists, or empty if it is itself an environment. */
    @Attribute
    String cubeDevEnvironmentName;

    /** Unique name of the Cube environment in which this asset exists, or empty if it is itself an environment. */
    @Attribute
    String cubeDevEnvironmentQualifiedName;

    /** Type of the Cube Cloud environment in which this asset exists (for example production, development, staging, or custom). */
    @Attribute
    String cubeDevEnvironmentType;

    /** Number of measures defined in or exposed by this cube or view; empty for environments, dimensions, measures, and segments. */
    @Attribute
    Long cubeDevMeasureCount;

    /** Ordinal position of this dimension, measure, or segment within its parent cube or view; empty for environments, cubes, and views. */
    @Attribute
    Integer cubeDevMemberOrder;

    /** Metadata for this asset in Cube, specifically everything under the 'meta' key of the cube, view, or member, as a JSON string; empty for environments. */
    @Attribute
    String cubeDevMeta;

    /** Number of segments defined in or exposed by this cube or view; empty for environments, dimensions, measures, and segments. */
    @Attribute
    Long cubeDevSegmentCount;

    /** Database name the Cube SQL API exposes for the environment in which this asset exists (the deployment slug for production, with a suffix for staging and development environments). */
    @Attribute
    String cubeDevSqlApiDatabase;

    /** Host name of the Cube SQL API endpoint for the environment in which this asset exists. */
    @Attribute
    String cubeDevSqlApiHost;

    /** View in which this segment is exposed. */
    @Attribute
    ICubeDevView cubeDevView;

    /** Simple name of the view in which this asset exists, if its parent is a view; empty for environments, cubes, views, and members of a cube. */
    @Attribute
    String cubeDevViewName;

    /** Unique name of the view in which this asset exists, if its parent is a view; empty for environments, cubes, views, and members of a cube. */
    @Attribute
    String cubeDevViewQualifiedName;

    /** Tasks to which this asset provides input. */
    @Attribute
    @Singular
    SortedSet<IAirflowTask> inputToAirflowTasks;

    /** Processes to which this asset provides input. */
    @Attribute
    @Singular
    SortedSet<ILineageProcess> inputToProcesses;

    /** TBC */
    @Attribute
    @Singular
    SortedSet<ISparkJob> inputToSparkJobs;

    /** Attributes implemented by this asset. */
    @Attribute
    @Singular
    SortedSet<IModelAttribute> modelImplementedAttributes;

    /** Entities implemented by this asset. */
    @Attribute
    @Singular
    SortedSet<IModelEntity> modelImplementedEntities;

    /** Tasks from which this asset is output. */
    @Attribute
    @Singular
    SortedSet<IAirflowTask> outputFromAirflowTasks;

    /** Processes from which this asset is produced as output. */
    @Attribute
    @Singular
    SortedSet<ILineageProcess> outputFromProcesses;

    /** TBC */
    @Attribute
    @Singular
    SortedSet<ISparkJob> outputFromSparkJobs;

    /** Partial fields contained in the asset. */
    @Attribute
    @Singular
    SortedSet<IPartialField> partialChildFields;

    /** Partial objects contained in the asset. */
    @Attribute
    @Singular
    SortedSet<IPartialObject> partialChildObjects;

    /** Access level for the semantic field (e.g., public_access/private_access). */
    @Attribute
    String semanticAccessModifier;

    /** Data type of the semantic field. */
    @Attribute
    String semanticDataType;

    /** Column name or SQL expression for the semantic field. */
    @Attribute
    String semanticExpression;

    /** Labels associated with the semantic field. */
    @Attribute
    @Singular
    SortedSet<String> semanticLabels;

    /** Sample values for the semantic field. */
    @Attribute
    @Singular
    SortedSet<String> semanticSampleValues;

    /** Alternative names or terms for the semantic field. */
    @Attribute
    @Singular
    SortedSet<String> semanticSynonyms;

    /** Detailed type of the semantic field (e.g., type of measure, type of dimension, or type of entity). */
    @Attribute
    String semanticType;

    /**
     * Builds the minimal object necessary to create a relationship to a CubeDevSegment, from a potentially
     * more-complete CubeDevSegment object.
     *
     * @return the minimal object necessary to relate to the CubeDevSegment
     * @throws InvalidRequestException if any of the minimal set of required properties for a CubeDevSegment relationship are not found in the initial object
     */
    @Override
    public CubeDevSegment trimToReference() throws InvalidRequestException {
        if (this.getGuid() != null && !this.getGuid().isEmpty()) {
            return refByGuid(this.getGuid());
        }
        if (this.getQualifiedName() != null && !this.getQualifiedName().isEmpty()) {
            return refByQualifiedName(this.getQualifiedName());
        }
        if (this.getUniqueAttributes() != null
                && this.getUniqueAttributes().getQualifiedName() != null
                && !this.getUniqueAttributes().getQualifiedName().isEmpty()) {
            return refByQualifiedName(this.getUniqueAttributes().getQualifiedName());
        }
        throw new InvalidRequestException(
                ErrorCode.MISSING_REQUIRED_RELATIONSHIP_PARAM, TYPE_NAME, "guid, qualifiedName");
    }

    /**
     * Start a fluent search that will return all CubeDevSegment assets.
     * Additional conditions can be chained onto the returned search before any
     * asset retrieval is attempted, ensuring all conditions are pushed-down for
     * optimal retrieval. Only active (non-archived) CubeDevSegment assets will be included.
     *
     * @param client connectivity to the Atlan tenant from which to retrieve the assets
     * @return a fluent search that includes all CubeDevSegment assets
     */
    public static FluentSearch.FluentSearchBuilder<?, ?> select(AtlanClient client) {
        return select(client, false);
    }

    /**
     * Start a fluent search that will return all CubeDevSegment assets.
     * Additional conditions can be chained onto the returned search before any
     * asset retrieval is attempted, ensuring all conditions are pushed-down for
     * optimal retrieval.
     *
     * @param client connectivity to the Atlan tenant from which to retrieve the assets
     * @param includeArchived when true, archived (soft-deleted) CubeDevSegments will be included
     * @return a fluent search that includes all CubeDevSegment assets
     */
    public static FluentSearch.FluentSearchBuilder<?, ?> select(AtlanClient client, boolean includeArchived) {
        FluentSearch.FluentSearchBuilder<?, ?> builder =
                FluentSearch.builder(client).where(Asset.TYPE_NAME.eq(TYPE_NAME));
        if (!includeArchived) {
            builder.active();
        }
        return builder;
    }

    /**
     * Reference to a CubeDevSegment by GUID. Use this to create a relationship to this CubeDevSegment,
     * where the relationship should be replaced.
     *
     * @param guid the GUID of the CubeDevSegment to reference
     * @return reference to a CubeDevSegment that can be used for defining a relationship to a CubeDevSegment
     */
    public static CubeDevSegment refByGuid(String guid) {
        return refByGuid(guid, Reference.SaveSemantic.REPLACE);
    }

    /**
     * Reference to a CubeDevSegment by GUID. Use this to create a relationship to this CubeDevSegment,
     * where you want to further control how that relationship should be updated (i.e. replaced,
     * appended, or removed).
     *
     * @param guid the GUID of the CubeDevSegment to reference
     * @param semantic how to save this relationship (replace all with this, append it, or remove it)
     * @return reference to a CubeDevSegment that can be used for defining a relationship to a CubeDevSegment
     */
    public static CubeDevSegment refByGuid(String guid, Reference.SaveSemantic semantic) {
        return CubeDevSegment._internal().guid(guid).semantic(semantic).build();
    }

    /**
     * Reference to a CubeDevSegment by qualifiedName. Use this to create a relationship to this CubeDevSegment,
     * where the relationship should be replaced.
     *
     * @param qualifiedName the qualifiedName of the CubeDevSegment to reference
     * @return reference to a CubeDevSegment that can be used for defining a relationship to a CubeDevSegment
     */
    public static CubeDevSegment refByQualifiedName(String qualifiedName) {
        return refByQualifiedName(qualifiedName, Reference.SaveSemantic.REPLACE);
    }

    /**
     * Reference to a CubeDevSegment by qualifiedName. Use this to create a relationship to this CubeDevSegment,
     * where you want to further control how that relationship should be updated (i.e. replaced,
     * appended, or removed).
     *
     * @param qualifiedName the qualifiedName of the CubeDevSegment to reference
     * @param semantic how to save this relationship (replace all with this, append it, or remove it)
     * @return reference to a CubeDevSegment that can be used for defining a relationship to a CubeDevSegment
     */
    public static CubeDevSegment refByQualifiedName(String qualifiedName, Reference.SaveSemantic semantic) {
        return CubeDevSegment._internal()
                .uniqueAttributes(
                        UniqueAttributes.builder().qualifiedName(qualifiedName).build())
                .semantic(semantic)
                .build();
    }

    /**
     * Retrieves a CubeDevSegment by one of its identifiers, complete with all of its relationships.
     *
     * @param client connectivity to the Atlan tenant from which to retrieve the asset
     * @param id of the CubeDevSegment to retrieve, either its GUID or its full qualifiedName
     * @return the requested full CubeDevSegment, complete with all of its relationships
     * @throws AtlanException on any error during the API invocation, such as the {@link NotFoundException} if the CubeDevSegment does not exist or the provided GUID is not a CubeDevSegment
     */
    @JsonIgnore
    public static CubeDevSegment get(AtlanClient client, String id) throws AtlanException {
        return get(client, id, false);
    }

    /**
     * Retrieves a CubeDevSegment by one of its identifiers, optionally complete with all of its relationships.
     *
     * @param client connectivity to the Atlan tenant from which to retrieve the asset
     * @param id of the CubeDevSegment to retrieve, either its GUID or its full qualifiedName
     * @param includeAllRelationships if true, all the asset's relationships will also be retrieved; if false, no relationships will be retrieved
     * @return the requested full CubeDevSegment, optionally complete with all of its relationships
     * @throws AtlanException on any error during the API invocation, such as the {@link NotFoundException} if the CubeDevSegment does not exist or the provided GUID is not a CubeDevSegment
     */
    @JsonIgnore
    public static CubeDevSegment get(AtlanClient client, String id, boolean includeAllRelationships)
            throws AtlanException {
        if (id == null) {
            throw new NotFoundException(ErrorCode.ASSET_NOT_FOUND_BY_GUID, "(null)");
        } else if (StringUtils.isUUID(id)) {
            Asset asset = Asset.get(client, id, includeAllRelationships);
            if (asset == null) {
                throw new NotFoundException(ErrorCode.ASSET_NOT_FOUND_BY_GUID, id);
            } else if (asset instanceof CubeDevSegment) {
                return (CubeDevSegment) asset;
            } else {
                throw new NotFoundException(ErrorCode.ASSET_NOT_TYPE_REQUESTED, id, TYPE_NAME);
            }
        } else {
            Asset asset = Asset.get(client, TYPE_NAME, id, includeAllRelationships);
            if (asset instanceof CubeDevSegment) {
                return (CubeDevSegment) asset;
            } else {
                throw new NotFoundException(ErrorCode.ASSET_NOT_FOUND_BY_QN, id, TYPE_NAME);
            }
        }
    }

    /**
     * Retrieves a CubeDevSegment by one of its identifiers, with only the requested attributes (and relationships).
     *
     * @param client connectivity to the Atlan tenant from which to retrieve the asset
     * @param id of the CubeDevSegment to retrieve, either its GUID or its full qualifiedName
     * @param attributes to retrieve for the CubeDevSegment, including any relationships
     * @return the requested CubeDevSegment, with only its minimal information and the requested attributes (and relationships)
     * @throws AtlanException on any error during the API invocation, such as the {@link NotFoundException} if the CubeDevSegment does not exist or the provided GUID is not a CubeDevSegment
     */
    @JsonIgnore
    public static CubeDevSegment get(AtlanClient client, String id, Collection<AtlanField> attributes)
            throws AtlanException {
        return get(client, id, attributes, Collections.emptyList());
    }

    /**
     * Retrieves a CubeDevSegment by one of its identifiers, with only the requested attributes (and relationships).
     *
     * @param client connectivity to the Atlan tenant from which to retrieve the asset
     * @param id of the CubeDevSegment to retrieve, either its GUID or its full qualifiedName
     * @param attributes to retrieve for the CubeDevSegment, including any relationships
     * @param attributesOnRelated to retrieve on each relationship retrieved for the CubeDevSegment
     * @return the requested CubeDevSegment, with only its minimal information and the requested attributes (and relationships)
     * @throws AtlanException on any error during the API invocation, such as the {@link NotFoundException} if the CubeDevSegment does not exist or the provided GUID is not a CubeDevSegment
     */
    @JsonIgnore
    public static CubeDevSegment get(
            AtlanClient client,
            String id,
            Collection<AtlanField> attributes,
            Collection<AtlanField> attributesOnRelated)
            throws AtlanException {
        if (id == null) {
            throw new NotFoundException(ErrorCode.ASSET_NOT_FOUND_BY_GUID, "(null)");
        } else if (StringUtils.isUUID(id)) {
            Optional<Asset> asset = CubeDevSegment.select(client)
                    .where(CubeDevSegment.GUID.eq(id))
                    .includesOnResults(attributes)
                    .includesOnRelations(attributesOnRelated)
                    .includeRelationshipAttributes(true)
                    .pageSize(1)
                    .stream()
                    .findFirst();
            if (!asset.isPresent()) {
                throw new NotFoundException(ErrorCode.ASSET_NOT_FOUND_BY_GUID, id);
            } else if (asset.get() instanceof CubeDevSegment) {
                return (CubeDevSegment) asset.get();
            } else {
                throw new NotFoundException(ErrorCode.ASSET_NOT_TYPE_REQUESTED, id, TYPE_NAME);
            }
        } else {
            Optional<Asset> asset = CubeDevSegment.select(client)
                    .where(CubeDevSegment.QUALIFIED_NAME.eq(id))
                    .includesOnResults(attributes)
                    .includesOnRelations(attributesOnRelated)
                    .includeRelationshipAttributes(true)
                    .pageSize(1)
                    .stream()
                    .findFirst();
            if (!asset.isPresent()) {
                throw new NotFoundException(ErrorCode.ASSET_NOT_FOUND_BY_QN, id, TYPE_NAME);
            } else if (asset.get() instanceof CubeDevSegment) {
                return (CubeDevSegment) asset.get();
            } else {
                throw new NotFoundException(ErrorCode.ASSET_NOT_TYPE_REQUESTED, id, TYPE_NAME);
            }
        }
    }

    /**
     * Restore the archived (soft-deleted) CubeDevSegment to active.
     *
     * @param client connectivity to the Atlan tenant on which to restore the asset
     * @param qualifiedName for the CubeDevSegment
     * @return true if the CubeDevSegment is now active, and false otherwise
     * @throws AtlanException on any API problems
     */
    public static boolean restore(AtlanClient client, String qualifiedName) throws AtlanException {
        return Asset.restore(client, TYPE_NAME, qualifiedName);
    }

    /**
     * Builds the minimal object necessary to update a CubeDevSegment.
     *
     * @param qualifiedName of the CubeDevSegment
     * @param name of the CubeDevSegment
     * @return the minimal request necessary to update the CubeDevSegment, as a builder
     */
    public static CubeDevSegmentBuilder<?, ?> updater(String qualifiedName, String name) {
        return CubeDevSegment._internal()
                .guid("-" + ThreadLocalRandom.current().nextLong(0, Long.MAX_VALUE - 1))
                .qualifiedName(qualifiedName)
                .name(name);
    }

    /**
     * Builds the minimal object necessary to apply an update to a CubeDevSegment,
     * from a potentially more-complete CubeDevSegment object.
     *
     * @return the minimal object necessary to update the CubeDevSegment, as a builder
     * @throws InvalidRequestException if any of the minimal set of required fields for a CubeDevSegment are not present in the initial object
     */
    @Override
    public CubeDevSegmentBuilder<?, ?> trimToRequired() throws InvalidRequestException {
        Map<String, String> map = new HashMap<>();
        map.put("qualifiedName", this.getQualifiedName());
        map.put("name", this.getName());
        validateRequired(TYPE_NAME, map);
        return updater(this.getQualifiedName(), this.getName());
    }

    public abstract static class CubeDevSegmentBuilder<C extends CubeDevSegment, B extends CubeDevSegmentBuilder<C, B>>
            extends Asset.AssetBuilder<C, B> {}

    /**
     * Remove the system description from a CubeDevSegment.
     *
     * @param client connectivity to the Atlan tenant on which to remove the asset's description
     * @param qualifiedName of the CubeDevSegment
     * @param name of the CubeDevSegment
     * @return the updated CubeDevSegment, or null if the removal failed
     * @throws AtlanException on any API problems
     */
    public static CubeDevSegment removeDescription(AtlanClient client, String qualifiedName, String name)
            throws AtlanException {
        return (CubeDevSegment) Asset.removeDescription(client, updater(qualifiedName, name));
    }

    /**
     * Remove the user's description from a CubeDevSegment.
     *
     * @param client connectivity to the Atlan tenant on which to remove the asset's description
     * @param qualifiedName of the CubeDevSegment
     * @param name of the CubeDevSegment
     * @return the updated CubeDevSegment, or null if the removal failed
     * @throws AtlanException on any API problems
     */
    public static CubeDevSegment removeUserDescription(AtlanClient client, String qualifiedName, String name)
            throws AtlanException {
        return (CubeDevSegment) Asset.removeUserDescription(client, updater(qualifiedName, name));
    }

    /**
     * Remove the owners from a CubeDevSegment.
     *
     * @param client connectivity to the Atlan tenant from which to remove the CubeDevSegment's owners
     * @param qualifiedName of the CubeDevSegment
     * @param name of the CubeDevSegment
     * @return the updated CubeDevSegment, or null if the removal failed
     * @throws AtlanException on any API problems
     */
    public static CubeDevSegment removeOwners(AtlanClient client, String qualifiedName, String name)
            throws AtlanException {
        return (CubeDevSegment) Asset.removeOwners(client, updater(qualifiedName, name));
    }

    /**
     * Update the certificate on a CubeDevSegment.
     *
     * @param client connectivity to the Atlan tenant on which to update the CubeDevSegment's certificate
     * @param qualifiedName of the CubeDevSegment
     * @param certificate to use
     * @param message (optional) message, or null if no message
     * @return the updated CubeDevSegment, or null if the update failed
     * @throws AtlanException on any API problems
     */
    public static CubeDevSegment updateCertificate(
            AtlanClient client, String qualifiedName, CertificateStatus certificate, String message)
            throws AtlanException {
        return (CubeDevSegment)
                Asset.updateCertificate(client, _internal(), TYPE_NAME, qualifiedName, certificate, message);
    }

    /**
     * Remove the certificate from a CubeDevSegment.
     *
     * @param client connectivity to the Atlan tenant from which to remove the CubeDevSegment's certificate
     * @param qualifiedName of the CubeDevSegment
     * @param name of the CubeDevSegment
     * @return the updated CubeDevSegment, or null if the removal failed
     * @throws AtlanException on any API problems
     */
    public static CubeDevSegment removeCertificate(AtlanClient client, String qualifiedName, String name)
            throws AtlanException {
        return (CubeDevSegment) Asset.removeCertificate(client, updater(qualifiedName, name));
    }

    /**
     * Update the announcement on a CubeDevSegment.
     *
     * @param client connectivity to the Atlan tenant on which to update the CubeDevSegment's announcement
     * @param qualifiedName of the CubeDevSegment
     * @param type type of announcement to set
     * @param title (optional) title of the announcement to set (or null for no title)
     * @param message (optional) message of the announcement to set (or null for no message)
     * @return the result of the update, or null if the update failed
     * @throws AtlanException on any API problems
     */
    public static CubeDevSegment updateAnnouncement(
            AtlanClient client, String qualifiedName, AtlanAnnouncementType type, String title, String message)
            throws AtlanException {
        return (CubeDevSegment)
                Asset.updateAnnouncement(client, _internal(), TYPE_NAME, qualifiedName, type, title, message);
    }

    /**
     * Remove the announcement from a CubeDevSegment.
     *
     * @param client connectivity to the Atlan client from which to remove the CubeDevSegment's announcement
     * @param qualifiedName of the CubeDevSegment
     * @param name of the CubeDevSegment
     * @return the updated CubeDevSegment, or null if the removal failed
     * @throws AtlanException on any API problems
     */
    public static CubeDevSegment removeAnnouncement(AtlanClient client, String qualifiedName, String name)
            throws AtlanException {
        return (CubeDevSegment) Asset.removeAnnouncement(client, updater(qualifiedName, name));
    }

    /**
     * Replace the terms linked to the CubeDevSegment.
     *
     * @param client connectivity to the Atlan tenant on which to replace the CubeDevSegment's assigned terms
     * @param qualifiedName for the CubeDevSegment
     * @param name human-readable name of the CubeDevSegment
     * @param terms the list of terms to replace on the CubeDevSegment, or null to remove all terms from the CubeDevSegment
     * @return the CubeDevSegment that was updated (note that it will NOT contain details of the replaced terms)
     * @throws AtlanException on any API problems
     */
    public static CubeDevSegment replaceTerms(
            AtlanClient client, String qualifiedName, String name, List<IGlossaryTerm> terms) throws AtlanException {
        return (CubeDevSegment) Asset.replaceTerms(client, updater(qualifiedName, name), terms);
    }

    /**
     * Link additional terms to the CubeDevSegment, without replacing existing terms linked to the CubeDevSegment.
     * Note: this operation must make two API calls — one to retrieve the CubeDevSegment's existing terms,
     * and a second to append the new terms.
     *
     * @param client connectivity to the Atlan tenant on which to append terms to the CubeDevSegment
     * @param qualifiedName for the CubeDevSegment
     * @param terms the list of terms to append to the CubeDevSegment
     * @return the CubeDevSegment that was updated  (note that it will NOT contain details of the appended terms)
     * @throws AtlanException on any API problems
     * @deprecated see {@link com.atlan.model.assets.Asset.AssetBuilder#appendAssignedTerm(GlossaryTerm)}
     */
    @Deprecated
    public static CubeDevSegment appendTerms(AtlanClient client, String qualifiedName, List<IGlossaryTerm> terms)
            throws AtlanException {
        return (CubeDevSegment) Asset.appendTerms(client, TYPE_NAME, qualifiedName, terms);
    }

    /**
     * Remove terms from a CubeDevSegment, without replacing all existing terms linked to the CubeDevSegment.
     * Note: this operation must make two API calls — one to retrieve the CubeDevSegment's existing terms,
     * and a second to remove the provided terms.
     *
     * @param client connectivity to the Atlan tenant from which to remove terms from the CubeDevSegment
     * @param qualifiedName for the CubeDevSegment
     * @param terms the list of terms to remove from the CubeDevSegment, which must be referenced by GUID
     * @return the CubeDevSegment that was updated (note that it will NOT contain details of the resulting terms)
     * @throws AtlanException on any API problems
     * @deprecated see {@link com.atlan.model.assets.Asset.AssetBuilder#removeAssignedTerm(GlossaryTerm)}
     */
    @Deprecated
    public static CubeDevSegment removeTerms(AtlanClient client, String qualifiedName, List<IGlossaryTerm> terms)
            throws AtlanException {
        return (CubeDevSegment) Asset.removeTerms(client, TYPE_NAME, qualifiedName, terms);
    }

    /**
     * Add Atlan tags to a CubeDevSegment, without replacing existing Atlan tags linked to the CubeDevSegment.
     * Note: this operation must make two API calls — one to retrieve the CubeDevSegment's existing Atlan tags,
     * and a second to append the new Atlan tags.
     *
     * @param client connectivity to the Atlan tenant on which to append Atlan tags to the CubeDevSegment
     * @param qualifiedName of the CubeDevSegment
     * @param atlanTagNames human-readable names of the Atlan tags to add
     * @throws AtlanException on any API problems
     * @return the updated CubeDevSegment
     * @deprecated see {@link com.atlan.model.assets.Asset.AssetBuilder#appendAtlanTags(List)}
     */
    @Deprecated
    public static CubeDevSegment appendAtlanTags(AtlanClient client, String qualifiedName, List<String> atlanTagNames)
            throws AtlanException {
        return (CubeDevSegment) Asset.appendAtlanTags(client, TYPE_NAME, qualifiedName, atlanTagNames);
    }

    /**
     * Add Atlan tags to a CubeDevSegment, without replacing existing Atlan tags linked to the CubeDevSegment.
     * Note: this operation must make two API calls — one to retrieve the CubeDevSegment's existing Atlan tags,
     * and a second to append the new Atlan tags.
     *
     * @param client connectivity to the Atlan tenant on which to append Atlan tags to the CubeDevSegment
     * @param qualifiedName of the CubeDevSegment
     * @param atlanTagNames human-readable names of the Atlan tags to add
     * @param propagate whether to propagate the Atlan tag (true) or not (false)
     * @param removePropagationsOnDelete whether to remove the propagated Atlan tags when the Atlan tag is removed from this asset (true) or not (false)
     * @param restrictLineagePropagation whether to avoid propagating through lineage (true) or do propagate through lineage (false)
     * @throws AtlanException on any API problems
     * @return the updated CubeDevSegment
     * @deprecated see {@link com.atlan.model.assets.Asset.AssetBuilder#appendAtlanTags(List, boolean, boolean, boolean, boolean)}
     */
    @Deprecated
    public static CubeDevSegment appendAtlanTags(
            AtlanClient client,
            String qualifiedName,
            List<String> atlanTagNames,
            boolean propagate,
            boolean removePropagationsOnDelete,
            boolean restrictLineagePropagation)
            throws AtlanException {
        return (CubeDevSegment) Asset.appendAtlanTags(
                client,
                TYPE_NAME,
                qualifiedName,
                atlanTagNames,
                propagate,
                removePropagationsOnDelete,
                restrictLineagePropagation);
    }

    /**
     * Remove an Atlan tag from a CubeDevSegment.
     *
     * @param client connectivity to the Atlan tenant from which to remove an Atlan tag from a CubeDevSegment
     * @param qualifiedName of the CubeDevSegment
     * @param atlanTagName human-readable name of the Atlan tag to remove
     * @throws AtlanException on any API problems, or if the Atlan tag does not exist on the CubeDevSegment
     * @deprecated see {@link com.atlan.model.assets.Asset.AssetBuilder#removeAtlanTag(String)}
     */
    @Deprecated
    public static void removeAtlanTag(AtlanClient client, String qualifiedName, String atlanTagName)
            throws AtlanException {
        Asset.removeAtlanTag(client, TYPE_NAME, qualifiedName, atlanTagName);
    }
}
