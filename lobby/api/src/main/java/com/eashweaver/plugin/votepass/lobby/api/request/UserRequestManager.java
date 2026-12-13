package com.eashweaver.plugin.votepass.lobby.api.request;

import com.eashweaver.plugin.votepass.api.data.request.RequestInformation;
import com.eashweaver.plugin.votepass.api.user.UserKey;
import com.eashweaver.plugin.votepass.lobby.api.data.user.PendingRequest;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public interface UserRequestManager {

    @NotNull CompletableFuture<RequestInformation> commit(@NotNull UserKey user, @NotNull PendingRequest request);

    @NotNull CompletableFuture<Void> update(@NotNull RequestInformation content);

    @NotNull CompletableFuture<@Nullable RequestInformation> lastFailed(@NotNull UserKey key, @NotNull String server);

}
