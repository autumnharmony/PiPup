package nl.rogro82.pipup

import android.app.Activity
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.support.v7.widget.LinearLayoutManager
import android.support.v7.widget.RecyclerView
import android.widget.LinearLayout

class Settings : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val apps = findViewById<RecyclerView>(R.id.apps)
        apps.layoutManager = LinearLayoutManager(this)

//
//                // You can use GridLayoutManager if you want multiple columns. Enter the number of columns as a parameter.
////        rv_animal_list.layoutManager = GridLayoutManager(this, 2)
//
//                // Access the RecyclerView Adapter and load the data into it
                apps.adapter = AppAdapter(getApps(), this)

    }

    fun getApps(): MutableList<ApplicationInfo>? {
        return packageManager.getInstalledApplications(PackageManager.GET_META_DATA);
    }
}
