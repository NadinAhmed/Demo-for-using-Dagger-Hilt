package com.example.products_app.modules

import com.example.di_starterapplication.data.repository.ProductsRepository
import com.example.di_starterapplication.data.repository.ProductsRepositoryImpl
import com.example.products_app.data.local.LocalDataSource
import com.example.products_app.data.local.ProductsLocalDataSource
import com.example.products_app.data.remote.ProductsRemoteDataSourceImpl
import com.example.products_app.data.remote.RemoteDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class Binders {

    @Binds
    abstract fun bindLocalDataSource(local: ProductsLocalDataSource): LocalDataSource

    @Binds
    abstract fun bindRemoteDataSource(remote: ProductsRemoteDataSourceImpl): RemoteDataSource

    @Binds
    abstract fun bindRepository(repository: ProductsRepositoryImpl): ProductsRepository
}