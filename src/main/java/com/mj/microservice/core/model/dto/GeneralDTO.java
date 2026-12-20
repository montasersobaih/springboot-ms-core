package com.mj.microservice.core.model.dto;

import java.util.Collection;

/**
 * @Project ms-core-framework
 * @Author Montaser.Sobaih
 * @Date 1/23/19
 */

public class GeneralDTO<T> {

    private T data;

    private MetadataDTO metadata;

    private Collection<HateoasDTO> links;

    protected GeneralDTO() {}

    public GeneralDTO(T data) {
        this.data = data;
    }

    public GeneralDTO(MetadataDTO metadata) {
        this.metadata = metadata;
    }

    public GeneralDTO(Collection<HateoasDTO> links) {
        this.links = links;
    }

    public GeneralDTO(T data, MetadataDTO metadata) {
        this.data = data;
        this.metadata = metadata;
    }

    public GeneralDTO(T data, Collection<HateoasDTO> links) {
        this.data = data;
        this.links = links;
    }

    public GeneralDTO(MetadataDTO metadata, Collection<HateoasDTO> links) {
        this.metadata = metadata;
        this.links = links;
    }

    public GeneralDTO(T data, MetadataDTO metadata, Collection<HateoasDTO> links) {
        this.data = data;
        this.metadata = metadata;
        this.links = links;
    }

    public T getData() {
        return data;
    }

    public MetadataDTO getMetadata() {
        return metadata;
    }

    public Collection<HateoasDTO> getLinks() {
        return links;
    }
}