package com.example.loginapplication

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var adapter: UserAdapter
    private lateinit var pref: PrefManager

    private val list = mutableListOf<User>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = AppDatabase.getDB(this)
        pref = PrefManager(this)

        val recycler = findViewById<RecyclerView>(R.id.recyclerView)
        val btnAdd = findViewById<FloatingActionButton>(R.id.btnAdd)
        val btnLogout = findViewById<ImageButton>(R.id.btnLogout)

        adapter = UserAdapter(list) {
            deleteUser(it)
        }

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        loadData()

        btnAdd.setOnClickListener {
            addUser()
        }

        btnLogout.setOnClickListener {
            pref.logout()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun loadData() {
        CoroutineScope(Dispatchers.IO).launch {
            val data = db.userDao().getAll()
            runOnUiThread {
                list.clear()
                list.addAll(data)
                adapter.notifyDataSetChanged()
            }
        }
    }

    private fun addUser() {
        val user = User(name = "User ${list.size + 1}", email = "user${list.size + 1}@email.com")

        CoroutineScope(Dispatchers.IO).launch {
            db.userDao().insert(user)
            loadData()
        }
    }

    private fun deleteUser(user: User) {
        CoroutineScope(Dispatchers.IO).launch {
            db.userDao().delete(user)
            loadData()
        }
    }
}
