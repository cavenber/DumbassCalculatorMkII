package com.cavenber.dumbasscalculatormk2.layout_logic.probability_calculations

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import com.cavenber.dumbasscalculatormk2.R
import com.cavenber.dumbasscalculatormk2.dependencies.DBHelper
import com.cavenber.dumbasscalculatormk2.dependencies.InputBase
import com.cavenber.dumbasscalculatormk2.dependencies.Num
import kotlin.math.exp
import kotlin.math.pow

class PoissonDistribution : Fragment() {
    lateinit var etL: EditText
    lateinit var rgS: RadioGroup
    lateinit var etK: EditText
    lateinit var tvAns: TextView
    lateinit var etAns: EditText

    lateinit var inputBase: InputBase

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_poisson_distribution, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etL = view.findViewById<EditText>(R.id.pd_l)
        rgS = view.findViewById<RadioGroup>(R.id.pd_grpS)
        etK = view.findViewById<EditText>(R.id.pd_k)
        tvAns = view.findViewById<TextView>(R.id.pd_ansTxt)
        etAns = view.findViewById<EditText>(R.id.pd_ans)

        etL.showSoftInputOnFocus = false
        etK.showSoftInputOnFocus = false

        rgS.setOnCheckedChangeListener { group, i ->
            val selected = view.findViewById<RadioButton>(i)
            val s = selected.text.toString()
            tvAns.setText("P(X $s k) = ")
        }

        inputBase = InputBase(
            view, requireContext(),
            {
                etL.setText("")
                rgS.check(R.id.pd_btnE)
                etK.setText("")
                etAns.setText("")
            },
            {
                val l = Num.evalToNum(etL.text.toString())
                val s = view.findViewById<RadioButton>(rgS.checkedRadioButtonId).text.toString()
                var k = Num.evalToNum(etK.text.toString())

                fun equation(): Double {
                    return exp(-l) * (l.pow(k) / Num.factorial(k.toInt()))
                }

                if (s == "=") {
                    val ans = equation()
                    etAns.setText(Num.toString(ans))

                } else if (s == ">") {
                    var ans = 0.0
                    while (0 <= k) {
                        ans += equation()
                        k--
                    }
                    ans = 1 - ans
                    etAns.setText(Num.toString(ans))

                } else if (s == ">=") {
                    var ans = 0.0
                    k--
                    while (0 <= k) {
                        ans += equation()
                        k--
                    }
                    ans = 1 - ans
                    etAns.setText(Num.toString(ans))

                } else if (s == "<") {
                    var ans = 0.0
                    k--
                    while (0 <= k) {
                        ans += equation()
                        k--
                    }
                    etAns.setText(Num.toString(ans))

                } else if (s == "<=") {
                    var ans = 0.0
                    while (0 <= k) {
                        ans += equation()
                        k--
                    }
                    etAns.setText(Num.toString(ans))

                } else throw RuntimeException()
            },
            {
                DBHelper(requireContext()).saveAnswer(
                    "Poisson Distribution",
                    String.format(
                        "l = %s | k = %s",
                        etL.text.toString(),
                        etK.text.toString()
                    ),
                    String.format("P(X %s k)", view.findViewById<RadioButton>(rgS.checkedRadioButtonId).text.toString()),
                    etAns.text.toString()
                )
            }
        )
        inputBase.etEmpty = etAns

        val listener = View.OnFocusChangeListener { v, hasFocus ->
            if (hasFocus) {
                inputBase.selected = v as EditText
            }
        }

        etL.onFocusChangeListener = listener
        etK.onFocusChangeListener = listener
    }
}