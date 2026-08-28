package com.buffel.searchview;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    ArrayList <HashMap <String,String> > arrayList=new ArrayList<>();
    HashMap <String,String> hashMap;

    ListView listView;
    ProgressBar progressBar;
    SearchView searchView;

    MyAdapter myAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView=findViewById(R.id.listView);
        progressBar=findViewById(R.id.progress);
        searchView=findViewById(R.id.searchView);


        progressBar.setVisibility(View.VISIBLE);
        String url="http://192.168.1.13/Apps/json_out_class_267_268.php";
        JsonArrayRequest jsonArrayRequest=new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                progressBar.setVisibility(View.GONE);

                try {
                    for (int x=0; x<response.length(); x++){
                        JSONObject jsonObject=response.getJSONObject(x);

                        String id=jsonObject.getString("id");
                        String name=jsonObject.getString("name");
                        String mobile=jsonObject.getString("mobile");
                        String email=jsonObject.getString("email");
                        String password=jsonObject.getString("password");


                        hashMap=new HashMap<>();
                        hashMap.put("id",id);
                        hashMap.put("name",name);
                        hashMap.put("mobile",mobile);
                        hashMap.put("email",email);
                        hashMap.put("password",password);
                        arrayList.add(hashMap);

                    }

                    myAdapter=new MyAdapter(arrayList);
                    listView.setAdapter(myAdapter);


                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                progressBar.setVisibility(View.VISIBLE);

            }
        });
        RequestQueue requestQueue= Volley.newRequestQueue(MainActivity.this);
        requestQueue.add(jsonArrayRequest);






        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                fileList(newText);
                return true;
            }
        });





    }//=================================oncreate end here================================


    public class MyAdapter extends BaseAdapter{

        ArrayList <HashMap <String,String> > MyarrayList;

        public MyAdapter(ArrayList<HashMap<String, String>> arrayList) {
            this.MyarrayList = arrayList;
        }


        public void setFilteredList(ArrayList<HashMap<String, String>> filteredList) {
            this.MyarrayList = filteredList;
            notifyDataSetChanged();
        }


        @Override
        public int getCount() {
            return MyarrayList.size();
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return 0;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {

            LayoutInflater layoutInflater=getLayoutInflater();
            View myView=layoutInflater.inflate(R.layout.item,null);

            TextView tid=myView.findViewById(R.id.id);
            TextView tname=myView.findViewById(R.id.name);
            TextView tnumber=myView.findViewById(R.id.mobile);
            TextView temail=myView.findViewById(R.id.email);
            TextView tpass=myView.findViewById(R.id.pass);

            hashMap=MyarrayList.get(position);
            String id=hashMap.get("id");
            String name=hashMap.get("name");
            String number=hashMap.get("mobile");
            String email=hashMap.get("email");
            String pass=hashMap.get("password");

            tid.setText(id); tname.setText(name); tnumber.setText(number); temail.setText(email); tpass.setText(pass);


            return myView;
        }
    }



    private void fileList(String newText) {
        ArrayList<HashMap<String, String>> arrayList1 = new ArrayList<>();
        for (HashMap<String, String> detailsItem : arrayList) {
            if (detailsItem.get("name").toLowerCase().contains(newText.toLowerCase())) {
                arrayList1.add(detailsItem);
            }
        }
        if (arrayList1.isEmpty()) {
            Toast.makeText(MainActivity.this, "No Data Found", Toast.LENGTH_SHORT).show();
        } else {
            myAdapter.setFilteredList(arrayList1);
        }
    }


}//========================================public class end here==========================