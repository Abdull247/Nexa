package error404.app.slybrowser.feature.history.data.di

import error404.app.slybrowser.core.data.persistence.NexaDatabase
import error404.app.slybrowser.feature.history.data.HistoryRepository
import error404.app.slybrowser.feature.history.data.HistoryRepositoryImpl
import error404.app.slybrowser.feature.history.data.persistence.HistoryDao
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class HistoryModule {

    @Binds
    @Singleton
    abstract fun bindHistoryRepository(impl: HistoryRepositoryImpl): HistoryRepository

    companion object {
        @Provides
        @Singleton
        fun provideHistoryDao(db: NexaDatabase): HistoryDao = db.historyDao()
    }
}
