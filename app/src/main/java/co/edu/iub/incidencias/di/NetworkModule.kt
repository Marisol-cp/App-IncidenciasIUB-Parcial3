package co.edu.iub.incidencias.di

import co.edu.iub.incidencias.core.network.AuthInterceptor
import co.edu.iub.incidencias.data.remote.AuthApi
import co.edu.iub.incidencias.data.remote.CatalogoApi
import co.edu.iub.incidencias.data.remote.IncidenciaApi
import co.edu.iub.incidencias.data.remote.QrApi
import co.edu.iub.incidencias.data.remote.UsuarioApi
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val BASE_URL = "https://proyecto-iub-incidencias.onrender.com/api/v1/"

    @Provides
    @Singleton
    fun provideGson(): Gson = GsonBuilder().create()

    @Provides
    @Singleton
    fun provideOkHttpClient(authInterceptor: AuthInterceptor): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(logging)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(gson: Gson, okHttpClient: OkHttpClient): Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create(gson))
        .build()

    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi = retrofit.create(AuthApi::class.java)

    @Provides
    @Singleton
    fun provideIncidenciaApi(retrofit: Retrofit): IncidenciaApi = retrofit.create(IncidenciaApi::class.java)

    @Provides
    @Singleton
    fun provideQrApi(retrofit: Retrofit): QrApi = retrofit.create(QrApi::class.java)

    @Provides
    @Singleton
    fun provideCatalogoApi(retrofit: Retrofit): CatalogoApi = retrofit.create(CatalogoApi::class.java)

    @Provides
    @Singleton
    fun provideUsuarioApi(retrofit: Retrofit): UsuarioApi = retrofit.create(UsuarioApi::class.java)
}
