package com.adquantum.avatars.helper.api.service;

import com.adquantum.avatars.helper.api.ao.StorageAvatarsAo;
import com.atlassian.activeobjects.external.ActiveObjects;

public interface AvatarService {


    public StorageAvatarsAo writeAvatar(String name, String id);

    public StorageAvatarsAo[] searchAvatarById( String id);

    public StorageAvatarsAo[] searchAvatarByName( String name);

    public StorageAvatarsAo editAvatar(String name,String id);

    public StorageAvatarsAo setAvatarId(String name,String id);

    public void deleteAllAvatars();

}
