package sebastian.gonzalez.guessthenumber

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    var maxValue = 100
    var minValue = 0
    var num = 0
    var won: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val guessings = findViewById<TextView>(R.id.tvGuessings)
        val down = findViewById<Button>(R.id.btnDown)
        val up = findViewById<Button>(R.id.btnUp)
        val generate = findViewById<Button>(R.id.btnGenerate)
        val guessed = findViewById<Button>(R.id.btnGuessed)

        generate.setOnClickListener {
            num = Random.nextInt(minValue, maxValue)
            guessings.setText(num.toString())
            generate.visibility = View.INVISIBLE
            guessed.visibility = View.VISIBLE
        }

        up.setOnClickListener {
            minValue = num
            if (checkingLimits()) {
                num = Random.nextInt(minValue, maxValue)
                guessings.setText(num.toString())
            } else {
                guessings.setText("No way, you won! :(")
            }
        }

        down.setOnClickListener {
            maxValue = num
            if (checkingLimits()) {
                num = Random.nextInt(minValue, maxValue)
                guessings.setText(num.toString())
            } else {
                guessings.setText("No way, you won! :(")
            }
        }

        guessed.setOnClickListener {
            if (!won) {
                guessings.setText("I guessed!, your number was: ${num.toString()}")
                guessed.setText("Play again")
                won = true
            } else {
                generate.visibility = View.VISIBLE
                guessings.setText("Tap on generate to start")
                guessed.visibility = View.GONE
                resetValues()
            }
        }
    }

    fun checkingLimits(): Boolean {
        return minValue != maxValue
    }

    fun resetValues() {
        minValue = 0
        maxValue = 0
        num = 0
        won = false
    }
}