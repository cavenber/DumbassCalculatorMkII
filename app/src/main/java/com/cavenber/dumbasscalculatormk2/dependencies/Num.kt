package com.cavenber.dumbasscalculatormk2.dependencies

import com.notkamui.keval.Keval

class Num {
    companion object {
        fun toString(num: Double) : String {
            if (num % 1.0 == 0.0) {
                return num.toInt().toString()
            } else {
                return num.toString()
            }
        }

        fun evalToNum(str: String) : Double {
            var string = str

            if (string == "2+2") { // easter egg for the radiohead song 2+2=5
                return 5.0
            }

            var openBracketCount = string.count{ it == '(' }
            var closeBracketCount = string.count { it == ')' }

            while (closeBracketCount < openBracketCount) {
                string += ")"

                openBracketCount = string.count{ it == '(' }
                closeBracketCount = string.count { it == ')' }
            }

            return Keval.eval(string)
        }

        fun evalMultiToNum(string: String) : List<Double> {
            val cleanString = string.removeSurrounding("[", "]")
            val parts = cleanString.split(Regex(",(?=(?:[^()]*\\([^()]*\\))*[^()]*$)"))

            var nums = mutableListOf<Double>()

            if (string == "Null") {
                return nums
            }

            for (i in parts.indices) {
                nums.add(evalToNum(parts[i]))
            }

            return nums
        }

        fun comb(n: Int, k: Int): Long {
            if (k < 0 || k > n) return 0
            if (k == 0 || k == n) return 1

            val kOpt = minOf(k, n - k)
            var result = 1L
            for (i in 1..kOpt) {
                result = result * (n - i + 1) / i
            }
            return result
        }

        fun factorial(n: Int): Long {
            require(n >= 0) { "Factorial is not defined for negative numbers" }
            var result = 1L
            for (i in 2..n) {
                result *= i
            }
            return result
        }
    }
}