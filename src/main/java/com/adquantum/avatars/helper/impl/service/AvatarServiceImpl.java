package com.adquantum.avatars.helper.impl.service;

import com.adquantum.avatars.helper.api.ao.StorageAvatarsAo;
import com.adquantum.avatars.helper.api.service.AvatarService;
import com.atlassian.activeobjects.external.ActiveObjects;
import com.atlassian.sal.api.transaction.TransactionCallback;
import net.java.ao.DBParam;
import net.java.ao.Query;

public class AvatarServiceImpl implements AvatarService {

    private final ActiveObjects ao;

    public AvatarServiceImpl(ActiveObjects ao) {
        this.ao = ao;
    }

    @Override
    public StorageAvatarsAo writeAvatar(String name, String id) {
        StorageAvatarsAo entity = null;
        if(searchAvatarById(id).length == 0 && searchAvatarByName(name).length == 0) {

             entity = ao.executeInTransaction(new TransactionCallback<StorageAvatarsAo>() {
                @Override
                public StorageAvatarsAo doInTransaction() {
                    final StorageAvatarsAo entity = ao.create(StorageAvatarsAo.class,
                            new DBParam("NAME", name),
                            new DBParam("ID_AVATAR", id));
                    entity.save();
                    return entity;
                }
            });
        }

        return entity;
    }

    @Override
    public StorageAvatarsAo editAvatar(String name, String id) {
        StorageAvatarsAo[] entity = searchAvatarById(id);

        if(entity != null) {
            StorageAvatarsAo[] duplicate = searchAvatarByName(name);
            if(duplicate.length > 0){
              ao.delete(duplicate);
            }
            entity[0].setName(name);
            entity[0].save();
        }

        return entity == null ? null : entity[0];
    }

    @Override
    public StorageAvatarsAo setAvatarId(String name, String id) {
        StorageAvatarsAo[] avatars = searchAvatarByName(name);
        if(avatars.length == 1){
            StorageAvatarsAo[] avatarsId = searchAvatarById(id);
            if(avatarsId.length == 0){
                avatars[0].setIdAvatar(id);
                avatars[0].save();
                return avatars[0];
            }
        }
        return null;
    }

    @Override
    public StorageAvatarsAo[] searchAvatarById(String id) {
        return ao.find(StorageAvatarsAo.class, Query.select().where("\"ID_AVATAR\" = (?)",id));
    }

    @Override
    public StorageAvatarsAo[] searchAvatarByName(String name) {
        return ao.find(StorageAvatarsAo.class, Query.select().where("\"NAME\" = (?)", name));
    }


    @Override
    public void deleteAllAvatars() {

        StorageAvatarsAo[] entity = ao.find(StorageAvatarsAo.class, Query.select());

        ao.delete(entity);

    }
}
