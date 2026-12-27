package error404.app.slybrowser.feature.update.data.di

import error404.app.slybrowser.feature.update.data.GitHubUpdateRepository
import error404.app.slybrowser.feature.update.data.UpdateRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class UpdateModule {

    @Binds
    @Singleton
    abstract fun bindUpdateRepository(
        impl: GitHubUpdateRepository
    ): UpdateRepository
}
