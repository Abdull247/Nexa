package error404.app.slybrowser.feature.browser.data.tabs.di

import error404.app.slybrowser.core.data.persistence.NexaDatabase
import error404.app.slybrowser.feature.browser.data.tabs.TabRepository
import error404.app.slybrowser.feature.browser.data.tabs.TabRepositoryImpl
import error404.app.slybrowser.feature.browser.data.tabs.persistence.TabsDao
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class TabsModule {

    @Binds
    @Singleton
    abstract fun bindTabRepository(impl: TabRepositoryImpl): TabRepository

    companion object {
        @Provides
        @Singleton
        fun provideTabsDao(db: NexaDatabase): TabsDao = db.tabsDao()
    }
}
