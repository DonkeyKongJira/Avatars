package com.adquantum.avatars.helper.api.ao;

import net.java.ao.Entity;
import net.java.ao.schema.NotNull;
import net.java.ao.schema.StringLength;
import net.java.ao.schema.Unique;

public interface StorageAvatarsAo extends Entity {

    @NotNull
    @Unique
    @StringLength(StringLength.UNLIMITED)
    String getName();
    void setName(String name);

    @NotNull
    @Unique
    String getIdAvatar();
    void setIdAvatar(String idAvatar);
}
