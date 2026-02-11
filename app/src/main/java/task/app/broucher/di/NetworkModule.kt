package task.app.broucher.di

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

import task.app.broucher.data.remote.ApiService
import task.app.broucher.data.respository.BrochureRepository
import task.app.broucher.data.respository.BrochureRepositoryImpl
import task.app.broucher.domain.GetFilteredBrochures
import task.app.broucher.util.ConstantUtils
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {


    /** Provides a Json instance with unknown keys ignored */
    @Provides
    @Singleton
    fun provideJson(): Json = Json { ignoreUnknownKeys = true }

    /** Provides a logging interceptor for OkHttp */
    @Provides
    @Singleton
    fun provideLoggingInterceptor() : HttpLoggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.NONE
    }

    /** Provides OkHttpClient with logging and timeout */
    @Provides
    @Singleton
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor
    ) : OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS)
            .addInterceptor(loggingInterceptor)
            .build()
    }

    /** Provides Retrofit instance configured with Json converter */
    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient) :Retrofit {
        val contentType = "application/json".toMediaType()
        val json = Json { ignoreUnknownKeys = true }
        return Retrofit.Builder()
            .baseUrl(ConstantUtils.BASE_URL)
            .addConverterFactory(json.asConverterFactory(contentType))
            .client(okHttpClient)
            .build()
    }

    /** Provides ApiService for network calls */
    @Provides
    @Singleton
    fun provideApiService (retrofit: Retrofit) : ApiService {
        return retrofit.create(ApiService::class.java)
    }

    /** Provides BrochureRepository implementation */
    @Provides
    @Singleton
    fun provideBrochureRepository(apiService: ApiService, json: Json) : BrochureRepository = BrochureRepositoryImpl(apiService, json)


    /** Provides domain use case for filtered brochures */
    @Provides
    @Singleton
    fun provideGetFilteredBrochures(repository: BrochureRepository) : GetFilteredBrochures =
        GetFilteredBrochures(repository)
}