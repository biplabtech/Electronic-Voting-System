package com.casestudy.candidate.dto;

import jakarta.validation.constraints.NotBlank;

public class CandidateRequest {

    @NotBlank(message = "Name is required.")
    private String name;

    @NotBlank(message = "Party is required.")
    private String party;

    @NotBlank(message = "Constituency is required.")
    private String constituency;

    @NotBlank(message = "Manifesto is required.")
    private String manifesto;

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
