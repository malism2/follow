package com.malism.follow

import com.malism.follow.ui.account.AccountViewModel
import com.malism.follow.ui.feed.FeedDetailViewModel
import com.malism.follow.ui.feed.FeedListViewModel
import com.malism.follow.ui.found.FoundViewModel
import com.malism.follow.ui.home.HomeViewModel
import com.malism.follow.ui.me.MeViewModel
import com.malism.follow.ui.subscription.SubscriptionViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

const val SERVER_PORT = 8080

val modelS = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::SubscriptionViewModel)
    viewModelOf(::FoundViewModel)
    viewModelOf(::MeViewModel)
    viewModelOf(::AccountViewModel)
    viewModelOf(::FeedListViewModel)
    viewModelOf(::FeedDetailViewModel)
}