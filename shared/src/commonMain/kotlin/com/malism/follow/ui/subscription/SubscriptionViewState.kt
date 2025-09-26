package com.malism.follow.ui.subscription

import com.malism.follow.http.response.Subscription
import com.malism.widget.mvi.ViewState

data class SubscriptionViewState(
    val isLoading: Boolean = false,
    val data: List<Subscription>? = null
): ViewState

