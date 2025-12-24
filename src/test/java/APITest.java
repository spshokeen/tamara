import Pojo.Categories;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Random;

import static io.restassured.RestAssured.given;

public class APITest {




    @Test
    public void test_1(){
        RestAssured.baseURI="https://dummyjson.com";

        Response resp = given()
                .contentType(ContentType.JSON)
                .when()
                .get("/products/categories")
                .then()
                .statusCode(200)
                .extract()
                .response();


        System.out.println("resp-->"+resp.asPrettyString());
      //  List<Categories> categoryList = resp.jsonPath().getList("",Categories.class);
        List<Categories> categoryList =
                resp.jsonPath().getList("", Categories.class);


        System.out.println("categoryList-->"+categoryList);

        Random random = new Random();
        String catName = categoryList.get(random.nextInt(categoryList.size()-1)).getName();


        Response resp2 = given()
                .when()
                .get("products/category/"+catName)
                .then()
                .statusCode(200)
                .extract()
                .response();

        System.out.println("category Details-->"+resp2.asPrettyString());


        Response resp3 = given()
                .when()
                .get("products?limit=10&skip=10&select=title,price")
                .then()
                .statusCode(200)
                .extract()
                .response();

        System.out.println("category Details-->"+resp3.asPrettyString());
        Assert.assertTrue(resp3.jsonPath().getList("products").size()>0);



    }
}
