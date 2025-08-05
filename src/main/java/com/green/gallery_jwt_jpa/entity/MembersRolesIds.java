package com.green.gallery_jwt_jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Getter
@NoArgsConstructor
@EqualsAndHashCode
@Embeddable // 포함될 수 있는
public class MembersRolesIds implements Serializable { // 복합키에는 항상 임플리먼츠해야함
    private Long memberId;
    @Column(length = 20)
    private String roleName;

    public MembersRolesIds(String roleName) {
        this.roleName = roleName;
    }
}
