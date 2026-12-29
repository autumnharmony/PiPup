package nl.rogro82.pipup

import android.content.Context
import android.content.pm.ApplicationInfo
import android.support.v7.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

class AppAdapter(private val apps: MutableList<ApplicationInfo>?, private val context: Context) :
    RecyclerView.Adapter<AppAdapter.ViewHolder>() {


    // Gets the number of animals in the list
    override fun getItemCount(): Int {
        if (apps != null) {
            return apps.size
        }
        return 0
    }

    // Inflates the item views
    override fun onCreateViewHolder(p0: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(context).inflate(
                R.layout.app_list_item, p0,
                false
            )
        )
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val enabled: Boolean = false
        var appInfo: ApplicationInfo = ApplicationInfo();
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val appInfo = apps?.get(position)
        holder.itemView.findViewById<TextView>(R.id.app_item_app_name).text =
            appInfo?.let { context.packageManager.getApplicationLabel(it).toString() } ?: ""
    }

}
