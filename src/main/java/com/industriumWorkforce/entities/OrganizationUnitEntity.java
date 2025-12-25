package com.industriumWorkforce.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "organization_unit")
public class OrganizationUnitEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "org_unit_id")
    private Long orgUnitId;

    @Column(name = "org_unit_code", unique = true, length = 20)
    private String orgUnitCode;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "type", length = 30)
    private String type;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_org_unit_id")
    private OrganizationUnitEntity parentOrgUnit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id")
    private AddressEntity address;

    @Column(name = "active")
    private Boolean active = true;
}

