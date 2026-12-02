package com.cavenber.dumbasscalculatormk2.layout_logic.probability_calculations

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import com.cavenber.dumbasscalculatormk2.R
import com.cavenber.dumbasscalculatormk2.dependencies.DBHelper
import com.cavenber.dumbasscalculatormk2.dependencies.InputBase
import com.cavenber.dumbasscalculatormk2.dependencies.Num
import org.json.JSONObject
import java.text.DecimalFormat

class NormalDistribution : Fragment() {
    lateinit var etNX: EditText
    lateinit var etXN: EditText
    lateinit var etM: EditText
    lateinit var etSD: EditText
    lateinit var etAns: EditText

    lateinit var inputBase: InputBase

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_normal_distribution, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etNX = view.findViewById<EditText>(R.id.nd_nx)
        etXN = view.findViewById<EditText>(R.id.nd_xn)
        etM = view.findViewById<EditText>(R.id.nd_m)
        etSD = view.findViewById<EditText>(R.id.nd_sd)
        etAns = view.findViewById<EditText>(R.id.nd_ans)

        etNX.showSoftInputOnFocus = false
        etXN.showSoftInputOnFocus = false
        etM.showSoftInputOnFocus = false
        etSD.showSoftInputOnFocus = false

        inputBase = InputBase(
            view, requireContext(),
            {
                etNX.setText("")
                etXN.setText("")
                etM.setText("")
                etSD.setText("")
                etAns.setText("")
            },
            {
                val zScoreTable = JSONObject(requireContext().assets.open("z_score_table.json")
                    .bufferedReader().use { it.readText() })

                if (etNX.text.toString().isEmpty()) {
                    val xn = Num.evalToNum(etXN.text.toString())
                    val m = Num.evalToNum(etM.text.toString())
                    val sd = Num.evalToNum(etSD.text.toString())

                    val zn = (xn - m) / sd

                    val ans: Double
                    if (zn >= 0) {
                        ans = 0.5 + zScoreTable.getDouble(DecimalFormat("0.00").format(zn).toString())
                    } else {
                        ans = 0.5 - zScoreTable.getDouble(DecimalFormat("0.00").format(-zn).toString())
                    }
                    etAns.setText(Num.toString(ans))

                } else if (etXN.text.toString().isEmpty()) {
                    val nx = Num.evalToNum(etNX.text.toString())
                    val m = Num.evalToNum(etM.text.toString())
                    val sd = Num.evalToNum(etSD.text.toString())

                    val zn = (nx - m) / sd

                    val ans: Double
                    if (zn >= 0) {
                        ans = 0.5 - zScoreTable.getDouble(DecimalFormat("0.00").format(zn).toString())
                    } else {
                        ans = 0.5 + zScoreTable.getDouble(DecimalFormat("0.00").format(-zn).toString())
                    }
                    etAns.setText(Num.toString(ans))

                } else {
                    val nx = Num.evalToNum(etNX.text.toString())
                    val xn = Num.evalToNum(etXN.text.toString())
                    val m = Num.evalToNum(etM.text.toString())
                    val sd = Num.evalToNum(etSD.text.toString())

                    val zn = (xn - m) / sd
                    val nz = (nx - m) / sd

                    val ans: Double
                    if (nz == 0.0) {
                        ans = zScoreTable.getDouble(DecimalFormat("0.00").format(zn).toString())
                    } else if (zn == 0.0) {
                        ans = zScoreTable.getDouble(DecimalFormat("0.00").format(-nz).toString())
                    } else {
                        ans = zScoreTable.getDouble(
                            DecimalFormat("0.00").format(zn).toString()
                        ) + zScoreTable.getDouble(
                            DecimalFormat("0.00").format(-nz).toString()
                        )
                    }
                    etAns.setText(Num.toString(ans))
                }
            },
            {
                DBHelper(requireContext()).saveAnswer(
                    "Normal Distribution",
                    String.format(
                        "%s < X < %s | m = %s | sd = %s",
                        etNX.text.toString(),
                        etXN.text.toString(),
                        etM.text.toString(),
                        etSD.text.toString()
                    ),
                    "f(x)",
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

        etNX.onFocusChangeListener = listener
        etXN.onFocusChangeListener = listener
        etM.onFocusChangeListener = listener
        etSD.onFocusChangeListener =listener
    }
}