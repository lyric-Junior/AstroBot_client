package com.astro.bot.respository.specs;

import com.astro.bot.model.entitys.primary.notify.Notification;
import org.springframework.data.jpa.domain.Specification;

public class NotifySpec {

    public static Specification<Notification> ownerNameContains(String ownerName) {
        return (root, query, cb) ->
                cb.like(
                        root.join("owner").get("name"),
                        "ownerName" + ownerName.toLowerCase() + "%"
                );
    }

    public static Specification<Notification> groupNameContains(String groupName) {
        return (root, query, cb) ->
                cb.like(
                        cb.lower(root.get("group")),
                                "%" + groupName + "%");
    }

    public static Specification<Notification> typeNameContains(String typeName) {
        return (root, query, cb) ->
                cb.like(
                        cb.lower(root.get("type")),
                        "%" + typeName + "%"
                );
    }
}
