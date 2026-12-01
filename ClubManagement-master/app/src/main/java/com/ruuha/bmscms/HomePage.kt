package com.ruuha.bmscms

import android.content.Intent
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.support.design.widget.NavigationView
import android.support.v4.view.GravityCompat
import android.support.v4.widget.DrawerLayout
import android.support.v7.app.ActionBarDrawerToggle
import android.support.v7.app.AppCompatActivity
import android.support.v7.widget.Toolbar
import android.view.MenuItem
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import br.com.bloder.magic.view.MagicButton
import com.firebase.ui.auth.AuthUI

class HomePage : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var listclubs: ImageButton
    private lateinit var addclub: ImageButton
    private lateinit var bemember: ImageButton
    private lateinit var btnfind: ImageButton
    private lateinit var btnEvent: ImageButton
    private lateinit var btnAbout: ImageButton
    private lateinit var btnBmsce: MagicButton

    private var toolbar: Toolbar? = null
    private var tv1: TextView? = null
    private var tv2: TextView? = null
    private var tv3: TextView? = null
    private var tv4: TextView? = null
    private var tv5: TextView? = null
    private var tv6: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.drawer_activity)

        tv1 = findViewById(R.id.textView15) as TextView
        val typeFace1 = Typeface.createFromAsset(assets, "fonts/Raleway-ExtraBold.ttf")
        tv1?.typeface = typeFace1

        tv2 = findViewById(R.id.textView16) as TextView
        val typeFace2 = Typeface.createFromAsset(assets, "fonts/Raleway-ExtraBold.ttf")
        tv2?.typeface = typeFace2

        tv3 = findViewById(R.id.textView17) as TextView
        val typeFace3 = Typeface.createFromAsset(assets, "fonts/Raleway-ExtraBold.ttf")
        tv3?.typeface = typeFace3

        tv4 = findViewById(R.id.textView18) as TextView
        val typeFace4 = Typeface.createFromAsset(assets, "fonts/Raleway-ExtraBold.ttf")
        tv4?.typeface = typeFace4

        tv5 = findViewById(R.id.textView19) as TextView
        val typeFace5 = Typeface.createFromAsset(assets, "fonts/Raleway-ExtraBold.ttf")
        tv5?.typeface = typeFace5

        tv6 = findViewById(R.id.textView21) as TextView
        val typeFace6 = Typeface.createFromAsset(assets, "fonts/Raleway-ExtraBold.ttf")
        tv6?.typeface = typeFace6

        toolbar = findViewById(R.id.toolbar) as Toolbar
        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(true)

        val drawer = findViewById(R.id.drawer_layout) as DrawerLayout
        val toggle = ActionBarDrawerToggle(
            this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close
        )
        drawer.addDrawerListener(toggle)
        toggle.syncState()

        val navigationView = findViewById(R.id.nav_view) as NavigationView
        navigationView.setNavigationItemSelectedListener(this)

        listclubs = findViewById(R.id.list_club) as ImageButton
        addclub = findViewById(R.id.add_club) as ImageButton
        bemember = findViewById(R.id.be_member) as ImageButton
        btnfind = findViewById(R.id.search) as ImageButton
        btnEvent = findViewById(R.id.add_event) as ImageButton
        btnAbout = findViewById(R.id.support) as ImageButton
        btnBmsce = findViewById(R.id.magic_button_bmsce) as MagicButton

        btnBmsce.setMagicButtonClickListener(View.OnClickListener {
            Toast.makeText(this@HomePage, "Moving to LPU website", Toast.LENGTH_SHORT).show()
            val browserintent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.lpu.in"))
            startActivity(browserintent)
        })

        btnAbout.setOnClickListener {
            val go1 = Intent(this@HomePage, AboutDev::class.java)
            startActivity(go1)
        }

        listclubs.setOnClickListener {
            val go = Intent(this@HomePage, ClubList::class.java)
            startActivity(go)
        }

        btnfind.setOnClickListener {
            val go = Intent(this@HomePage, StudentList::class.java)
            startActivity(go)
        }

        addclub.setOnClickListener {
            val go = Intent(this@HomePage, ListClubs::class.java)
            startActivity(go)
        }

        bemember.setOnClickListener {
            val go = Intent(this@HomePage, StudentDetailsInput::class.java)
            startActivity(go)
        }

        btnEvent.setOnClickListener {
            val go = Intent(this@HomePage, EventHandler::class.java)
            startActivity(go)
        }
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        val id = item.itemId

        when (id) {
            R.id.idItem1 -> {
                val go = Intent(this@HomePage, StudentDetailsInput::class.java)
                startActivity(go)
            }
            R.id.idItem2 -> {
                val go = Intent(this@HomePage, EventHandler::class.java)
                startActivity(go)
            }
            R.id.idItem3 -> {
                val go = Intent(this@HomePage, ListClubs::class.java)
                startActivity(go)
            }
            R.id.idItem4 -> {
                val go = Intent(this@HomePage, ClubList::class.java)
                startActivity(go)
            }
            R.id.idItem5 -> {
                val go = Intent(this@HomePage, StudentList::class.java)
                startActivity(go)
            }
            R.id.idItem6 -> {
                Toast.makeText(this, item.title, Toast.LENGTH_SHORT).show()
            }
            R.id.idItem7 -> {
                Toast.makeText(this@HomePage, "Moving to LPU website", Toast.LENGTH_SHORT).show()
                val browserintent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.lpu.in"))
                startActivity(browserintent)
            }
            R.id.idItem8 -> {
                AuthUI.getInstance()
                    .signOut(this)
                    .addOnCompleteListener {
                        Toast.makeText(this@HomePage, "User logged Out", Toast.LENGTH_SHORT).show()
                        finish()
                    }
            }
        }
        val drawer = findViewById(R.id.drawer_layout) as DrawerLayout
        drawer.closeDrawer(GravityCompat.START)
        return true
    }
}
