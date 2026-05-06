package com.casestudy.candidate.dto;

public class CandidateResponse {

    private Long id;
    private String name;
    private String party;
    private String constituency;
    private String manifesto;

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public String getParty() {
        return party;
    }

    public void setParty(final String party) {
        this.party = party;
    }

    public String getConstituency() {
        return constituency;
    }

    public void setConstituency(final String constituency) {
        this.constituency = constituency;
    }

    public String getManifesto() {
        return manifesto;
    }

    public void setManifesto(final String manifesto) {
        this.manifesto = manifesto;
    }
}
