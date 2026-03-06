package api;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface InterfaceAPI {
    @POST("authentication/login/")
    Call<Model_CurrentUser> loginWithCredentials(@Body Model_CurrentUser user);

    @GET("authentication/current-user/")//<========================================================= USUARIOS
    Call<Model_CurrentUser> getType(@Header("authorization") String auth);

    @GET("parties/parties_schedule/")
    Call<List<Model_PartiesSchedule>> getParties(@Header("authorization") String auth);

    @GET("schedules/regimes/")
    Call<List<Model_Regime>> getRegimes(@Header("authorization") String auth);

    @GET("schedules/schedules/")
    Call<List<Model_Schedule>> getSchedule(@Header("authorization") String auth);

    @GET("companies/companies/")
    Call<List<Model_Company>> getCompany(@Header("authorization") String auth);

    @GET ("companies/operation/")
    Call<List<Model_OperationSchudule>> getOperations(@Header("authorization") String auth);

    @GET ("schedules/schedules/{idItem}")
    Call<List<Model_ScheduleSchedule>> getOcurrences(@Header("authorization") String auth, @Path("idItem") String idItem);

    // schedule/schedule/
    // schedule/regime/
}