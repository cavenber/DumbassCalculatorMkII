package com.cavenber.dumbasscalculatormk2.layout_logic

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.cavenber.dumbasscalculatormk2.R
import com.cavenber.dumbasscalculatormk2.dependencies.Copier
import com.cavenber.dumbasscalculatormk2.layout_logic.basic_calculations.ArithmeticOperation
import com.cavenber.dumbasscalculatormk2.layout_logic.sequence_n_series.ArithmeticSequence
import com.cavenber.dumbasscalculatormk2.layout_logic.sequence_n_series.ArithmeticSeries
import com.cavenber.dumbasscalculatormk2.layout_logic.triangular_calculations.CosineFormula
import com.cavenber.dumbasscalculatormk2.layout_logic.variations.DirectVariation
import com.cavenber.dumbasscalculatormk2.layout_logic.geometry_calculations.DistanceFormula
import com.cavenber.dumbasscalculatormk2.layout_logic.probability_calculations.ExpectedValue
import com.cavenber.dumbasscalculatormk2.layout_logic.sequence_n_series.GeometricSequence
import com.cavenber.dumbasscalculatormk2.layout_logic.sequence_n_series.GeometricSeries
import com.cavenber.dumbasscalculatormk2.layout_logic.variations.InverseVariation
import com.cavenber.dumbasscalculatormk2.layout_logic.geometry_calculations.LineEquation
import com.cavenber.dumbasscalculatormk2.layout_logic.geometry_calculations.LineSlope
import com.cavenber.dumbasscalculatormk2.layout_logic.geometry_calculations.MidPoint
import com.cavenber.dumbasscalculatormk2.layout_logic.triangular_calculations.PythagoreanTheorem
import com.cavenber.dumbasscalculatormk2.layout_logic.basic_calculations.QuadraticEquation
import com.cavenber.dumbasscalculatormk2.layout_logic.probability_calculations.BinomialDistribution
import com.cavenber.dumbasscalculatormk2.layout_logic.probability_calculations.NormalDistribution
import com.cavenber.dumbasscalculatormk2.layout_logic.probability_calculations.PoissonDistribution
import com.cavenber.dumbasscalculatormk2.layout_logic.triangular_calculations.SineFormula
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    lateinit var drawerLayout: DrawerLayout

    lateinit var nv_side: NavigationView
    lateinit var tv_snv: TextView

    lateinit var toolbar: Toolbar
    lateinit var toggle: ActionBarDrawerToggle

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        drawerLayout = findViewById(R.id.main)

        nv_side = findViewById(R.id.nv_side)
        tv_snv = findViewById(R.id.tv_snv)

        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        toggle = ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close)
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction().replace(
                R.id.program_container,
                ArithmeticOperation()
            ).commit()

            tv_snv.text = "Arithmetic Operation"
        }

        // sidebar item selection logic
        nv_side.setNavigationItemSelectedListener(NavigationView.OnNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.snv_arithmetic_operation -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        ArithmeticOperation()
                    ).commit()

                }
                R.id.snv_quadratic_equation -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        QuadraticEquation()
                    ).commit()
                }
                R.id.snv_variation_direct -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        DirectVariation()
                    ).commit()
                }
                R.id.snv_variation_inverse -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        InverseVariation()
                    ).commit()
                }
                R.id.snv_arithmetic_sequence -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        ArithmeticSequence()
                    ).commit()
                }
                R.id.snv_arithmetic_series -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        ArithmeticSeries()
                    ).commit()
                }
                R.id.snv_geometric_sequence -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        GeometricSequence()
                    ).commit()
                }
                R.id.snv_geometric_series -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        GeometricSeries()
                    ).commit()
                }
                R.id.snv_mid_point -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        MidPoint()
                    ).commit()
                }
                R.id.snv_line_slope -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        LineSlope()
                    ).commit()
                }
                R.id.snv_line_equation -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        LineEquation()
                    ).commit()
                }
                R.id.snv_distance_formula -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        DistanceFormula()
                    ).commit()
                }
                R.id.snv_pythagorean_theorem -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        PythagoreanTheorem()
                    ).commit()
                }
                R.id.snv_sine_formula -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        SineFormula()
                    ).commit()
                }
                R.id.snv_cosine_formula -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        CosineFormula()
                    ).commit()
                }
                R.id.snv_expected_value -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        ExpectedValue()
                    ).commit()
                }
                R.id.snv_binomial_distribution -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        BinomialDistribution()
                    ).commit()
                }
                R.id.snv_poisson_distribution -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        PoissonDistribution()
                    ).commit()
                }
                R.id.snv_normal_distribution -> {
                    supportFragmentManager.beginTransaction().replace(
                        R.id.program_container,
                        NormalDistribution()
                    ).commit()
                }
            }
            tv_snv.text = item.title
            drawerLayout.closeDrawers()
            true
        })
    }

    // options menu aka 3 dots thingy's initiation logic
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.options_menu, menu)
        return true
    }

    // options menu item selection logic
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.om_display_calculations -> {
                supportFragmentManager.beginTransaction().replace(
                    R.id.program_container,
                    CalculationLog()
                ).commit()
                tv_snv.text = item.title
            }
            R.id.om_manual -> {
                supportFragmentManager.beginTransaction().replace(R.id.program_container, Manual()).commit()
                tv_snv.text = item.title
            }
            R.id.om_copy_calculation -> {
                Copier.mostRecentCalculation(applicationContext)
            }
            R.id.om_copy_answer -> {
                Copier.mostRecentAnswer(applicationContext)
            }
        }
        return true
    }
}