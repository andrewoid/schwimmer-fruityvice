package schwimmer.fruityvice.unsplash;

import io.reactivex.rxjava3.core.Single;
import retrofit2.http.GET;
import retrofit2.http.Query;

interface UnsplashService {

    @GET("/search/photos")
    Single<Photos> search(
            @Query("client_id") String clientId,
            @Query("query") String query
    );

}
