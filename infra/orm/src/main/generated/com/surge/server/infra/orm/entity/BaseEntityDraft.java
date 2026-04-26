package com.surge.server.infra.orm.entity;

import java.lang.Long;
import java.time.LocalDateTime;
import java.util.Collections;
import org.babyfish.jimmer.Draft;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.lang.OldChain;
import org.babyfish.jimmer.meta.ImmutablePropCategory;
import org.babyfish.jimmer.meta.ImmutableType;

@GeneratedBy(
        type = BaseEntity.class
)
public interface BaseEntityDraft extends BaseEntity, Draft {
    BaseEntityDraft.Producer $ = Producer.INSTANCE;

    /**
     * 创建者
     */
    @OldChain
    BaseEntityDraft setCreateBy(Long createBy);

    /**
     * 创建时间
     */
    @OldChain
    BaseEntityDraft setCreateTime(LocalDateTime createTime);

    /**
     * 更新者
     */
    @OldChain
    BaseEntityDraft setUpdateBy(Long updateBy);

    /**
     * 更新时间
     */
    @OldChain
    BaseEntityDraft setUpdateTime(LocalDateTime updateTime);

    @GeneratedBy(
            type = BaseEntity.class
    )
    class Producer {
        static final Producer INSTANCE = new Producer();

        public static final ImmutableType TYPE = ImmutableType
            .newBuilder(
                "0.10.6",
                BaseEntity.class,
                Collections.emptyList(),
                null
            )
            .add(-1, "createBy", ImmutablePropCategory.SCALAR, Long.class, true)
            .add(-1, "createTime", ImmutablePropCategory.SCALAR, LocalDateTime.class, true)
            .add(-1, "updateBy", ImmutablePropCategory.SCALAR, Long.class, true)
            .add(-1, "updateTime", ImmutablePropCategory.SCALAR, LocalDateTime.class, true)
            .build();

        private Producer() {
        }
    }
}
