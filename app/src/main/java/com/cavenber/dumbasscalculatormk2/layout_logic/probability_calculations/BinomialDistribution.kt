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
import kotlin.math.pow

class BinomialDistribution : Fragment() {
    lateinit var etN: EditText
    lateinit var rgS: RadioGroup
    lateinit var etK: EditText
    lateinit var etP: EditText
    lateinit var tvAns: TextView
    lateinit var etAns: EditText

    lateinit var inputBase: InputBase

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_binomial_distribution, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etN = view.findViewById<EditText>(R.id.bd_n)
        rgS = view.findViewById<RadioGroup>(R.id.bd_grpS)
        etK = view.findViewById<EditText>(R.id.bd_k)
        etP = view.findViewById<EditText>(R.id.bd_p)
        tvAns = view.findViewById<TextView>(R.id.bd_ansTxt)
        etAns = view.findViewById<EditText>(R.id.bd_ans)

        etN.showSoftInputOnFocus = false
        etK.showSoftInputOnFocus = false
        etP.showSoftInputOnFocus = false

        rgS.setOnCheckedChangeListener { group, i ->
            val selected = view.findViewById<RadioButton>(i)
            val s = selected.text.toString()
            tvAns.setText("P(X $s k) = ")
        }

        inputBase = InputBase(
            view, requireContext(),
            {
                etN.setText("")
                rgS.check(R.id.bd_btnE)
                etK.setText("")
                etP.setText("")
                etAns.setText("")
            },
            {
                val n = Num.evalToNum(etN.text.toString())
                val s = view.findViewById<RadioButton>(rgS.checkedRadioButtonId).text.toString()
                var k = Num.evalToNum(etK.text.toString())
                val p = Num.evalToNum(etP.text.toString())

                fun equation(): Double {
                    return Num.comb(n.toInt(), k.toInt()) * p.pow(k) * (1 - p).pow(n - k)
                }

                if (n < k)
                    throw RuntimeException()

                if (s == "=") {
                    val ans = equation()
                    etAns.setText(Num.toString(ans))

                } else if (s == ">") {
                    var ans = 0.0
                    while (n > k) {
                        ans += equation()
                        k++
                    }
                    etAns.setText(Num.toString(ans))

                } else if (s == ">=") {
                    var ans = 0.0
                    while (n >= k) {
                        ans += equation()
                        k++
                    }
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
                    "Binomial Distribution",
                    String.format(
                        "n = %s | k = %s | p = %s",
                        etN.text.toString(),
                        etK.text.toString(),
                        etP.text.toString()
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

        etN.onFocusChangeListener = listener
        etK.onFocusChangeListener = listener
        etP.onFocusChangeListener = listener
    }
}