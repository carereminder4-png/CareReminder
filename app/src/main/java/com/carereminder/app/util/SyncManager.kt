package com.carereminder.app.util

import android.content.Context
import com.carereminder.app.di.RepositoryProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

object SyncManager {

    private val coroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun initialize(context: Context) {
        val observer = NetworkConnectivityObserver(context)
        
        coroutineScope.launch {
            observer.observe()
                .distinctUntilChanged()
                .collect { status ->
                    if (status == NetworkConnectivityObserver.Status.Available) {
                        try {
                            RepositoryProvider.taskRepository.syncPendingChanges()
                        } catch (e: Exception) {
                        }
                    }
                }
        }
    }
}
