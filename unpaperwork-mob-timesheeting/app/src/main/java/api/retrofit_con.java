package api;

import android.app.Application;

import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.TimeUnit;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

import global.data_global;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class retrofit_con extends AppCompatActivity {

    private static String BASE_URL;
    private static Retrofit retrofit;
    data_global datos = (data_global) getApplication();

    public retrofit_con(){
        this.BASE_URL = datos.getCADENA();
    }

    public String getBASE_URL(){ return BASE_URL; }

    public static Retrofit getRetrofitInstance(){
        if (retrofit == null) {
            OkHttpClient client = new OkHttpClient.Builder()
                    .hostnameVerifier(new HostnameVerifier() {
                        @Override
                        public boolean verify(String hostname, SSLSession session) {
                            HostnameVerifier hv = HttpsURLConnection.getDefaultHostnameVerifier();
                            return true;
                        }
                    })
                    .connectTimeout(100, TimeUnit.SECONDS)
                    .readTimeout(100,TimeUnit.SECONDS).build();
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }


}
