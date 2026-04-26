package com.surge.server.modules.system.entity;

import org.babyfish.jimmer.DraftConsumer;
import org.babyfish.jimmer.internal.GeneratedBy;

@GeneratedBy
public interface Immutables {
    static Dict createDict(DraftConsumer<DictDraft> block) {
        return DictDraft.$.produce(block);
    }

    static Dict createDict(Dict base, DraftConsumer<DictDraft> block) {
        return DictDraft.$.produce(base, block);
    }

    static DictItem createDictItem(DraftConsumer<DictItemDraft> block) {
        return DictItemDraft.$.produce(block);
    }

    static DictItem createDictItem(DictItem base, DraftConsumer<DictItemDraft> block) {
        return DictItemDraft.$.produce(base, block);
    }

    static Organization createOrganization(DraftConsumer<OrganizationDraft> block) {
        return OrganizationDraft.$.produce(block);
    }

    static Organization createOrganization(Organization base,
            DraftConsumer<OrganizationDraft> block) {
        return OrganizationDraft.$.produce(base, block);
    }

    static Permission createPermission(DraftConsumer<PermissionDraft> block) {
        return PermissionDraft.$.produce(block);
    }

    static Permission createPermission(Permission base, DraftConsumer<PermissionDraft> block) {
        return PermissionDraft.$.produce(base, block);
    }

    static Role createRole(DraftConsumer<RoleDraft> block) {
        return RoleDraft.$.produce(block);
    }

    static Role createRole(Role base, DraftConsumer<RoleDraft> block) {
        return RoleDraft.$.produce(base, block);
    }

    static User createUser(DraftConsumer<UserDraft> block) {
        return UserDraft.$.produce(block);
    }

    static User createUser(User base, DraftConsumer<UserDraft> block) {
        return UserDraft.$.produce(base, block);
    }
}
