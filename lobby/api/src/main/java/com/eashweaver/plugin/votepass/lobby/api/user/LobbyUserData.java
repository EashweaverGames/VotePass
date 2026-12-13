package com.eashweaver.plugin.votepass.lobby.api.user;

import com.eashweaver.plugin.votepass.api.data.request.RequestInformation;
import com.eashweaver.plugin.votepass.api.user.UserData;
import com.eashweaver.plugin.votepass.lobby.api.data.server.ServerSettings;
import com.eashweaver.plugin.votepass.lobby.api.data.user.PendingRequest;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;

import java.util.Map;
import java.util.Set;

public interface LobbyUserData extends UserData {

    @Unmodifiable
    @NotNull Map<Integer, RequestInformation> listRequests();

    @Unmodifiable
    @NotNull Set<String> listPassedServers();

    default boolean isPassed(@NotNull String serverID) {
        return listPassedServers().contains(serverID);
    }

    @Nullable PendingRequest getPendingRequest();

    void removePendingRequest();

    @NotNull PendingRequest createPendingRequest(@NotNull ServerSettings settings);

    void addRequest(@NotNull RequestInformation content);

    void removeRequest(int id);

    @Nullable RequestInformation getRequest(int requestID);

    @Nullable RequestInformation getServerRequest(String serverID);

    default boolean hasRequested(@NotNull String serverID) {
        return listRequests().values().stream().anyMatch(requestContent -> requestContent.getServer().equals(serverID));
    }

}
