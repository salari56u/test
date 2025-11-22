package ir.dunijet.dunifoodsimple.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ir.dunijet.dunifoodsimple.database.UserEntity // مطمئن شوید این ایمپورت صحیح است
import ir.dunijet.dunifoodsimple.databinding.ItemUserManagementBinding // این فایل را در مرحله بعد ایجاد خواهیم کرد

class UserManagementAdapter(
    private var users: List<UserEntity>,
    private val onItemClick: (UserEntity) -> Unit // می‌توانید برای کلیک روی آیتم از آن استفاده کنید
) : RecyclerView.Adapter<UserManagementAdapter.UserViewHolder>() {

    class UserViewHolder(val binding: ItemUserManagementBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserManagementBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        holder.binding.apply {
            // فرض می‌کنیم Viewهای زیر در item_user_management.xml وجود دارند
            txtUsername.text = user.username
            txtRole.text = user.role // نمایش نقش کاربر
            // می‌توانید Viewهای دیگری مانند ایمیل، تاریخ ثبت‌نام و... را نیز اضافه کنید.

            root.setOnClickListener {
                onItemClick(user)
            }
        }
    }

    override fun getItemCount(): Int = users.size

    // متد برای به‌روزرسانی لیست کاربران
    fun updateUserList(newList: List<UserEntity>) {
        users = newList
        notifyDataSetChanged() // به RecyclerView اطلاع می‌دهد که داده‌ها تغییر کرده‌اند
    }
}
