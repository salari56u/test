package ir.dunijet.dunifoodsimple.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ir.dunijet.dunifoodsimple.R
import ir.dunijet.dunifoodsimple.database.UserEntity

class UserAdapter(private val userList: MutableList<UserEntity>) :
    RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtUsername: TextView = itemView.findViewById(R.id.txt_username)
        val txtRole: TextView = itemView.findViewById(R.id.txt_role)
        val txtFirstName: TextView = itemView.findViewById(R.id.txt_first_name) // از item_user.xml
        val txtLastName: TextView = itemView.findViewById(R.id.txt_last_name)   // از item_user.xml
        val txtEmail: TextView = itemView.findViewById(R.id.txt_email)         // از item_user.xml
        val txtPhone: TextView = itemView.findViewById(R.id.txt_phone)         // از item_user.xml
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_user, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = userList[position]
        holder.txtUsername.text = "نام کاربری: ${user.username}"
        holder.txtRole.text = "نقش: ${user.role}"
        holder.txtFirstName.text = "نام: ${user.firstName}" // دسترسی به فیلدهای جدید
        holder.txtLastName.text = "نام خانوادگی: ${user.lastName}"
        holder.txtEmail.text = "ایمیل: ${user.email}"
        holder.txtPhone.text = "تلفن: ${user.phone}"
    }

    override fun getItemCount(): Int = userList.size

    fun updateUsers(newUsers: List<UserEntity>) {
        userList.clear()
        userList.addAll(newUsers)
        notifyDataSetChanged()
    }
}
