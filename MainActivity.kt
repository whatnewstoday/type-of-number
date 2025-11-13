import android.R
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.sqrt

class MainActivity : AppCompatActivity() {
    private var editTextN: EditText? = null
    private var radioGroup: RadioGroup? = null
    private var listView: ListView? = null
    private var textNoResult: TextView? = null
    private var adapter: ArrayAdapter<String?>? = null
    private var listData: ArrayList<String?>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextN = findViewById<EditText?>(R.id.editTextN)
        radioGroup = findViewById<RadioGroup?>(R.id.radioGroup)
        listView = findViewById<ListView?>(R.id.listView)
        textNoResult = findViewById<TextView?>(R.id.textNoResult)

        listData = ArrayList<String?>()
        adapter = ArrayAdapter<String?>(this, R.layout.simple_list_item_1, listData)
        listView!!.setAdapter(adapter)

        // Mặc định chọn số chẵn
        (findViewById<View?>(R.id.radioEven) as RadioButton).setChecked(true)

        // TextWatcher cho EditText
        editTextN!!.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                generateList()
            }

            // Các method khác empty
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Listener cho RadioGroup
        radioGroup!!.setOnCheckedChangeListener(object : RadioGroup.OnCheckedChangeListener {
            override fun onCheckedChanged(group: RadioGroup?, checkedId: Int) {
                generateList()
            }
        })

        // Khởi tạo danh sách ban đầu
        generateList()
    }

    private fun generateList() {
        val nText = editTextN!!.getText().toString().trim { it <= ' ' }
        if (nText.isEmpty()) {
            listData!!.clear()
            adapter!!.notifyDataSetChanged()
            showList(false)
            return
        }
        val N = nText.toInt()

        listData!!.clear()
        val selectedId = radioGroup!!.getCheckedRadioButtonId()
        if (selectedId == R.id.radioEven) {
            var i = 1
            while (i < N) {
                listData!!.add((i * 2).toString()) // Even: 2,4,6,...
                i += 2
            }
        } else if (selectedId == R.id.radioOdd) {
            var i = 1
            while (i < N) {
                listData!!.add(i.toString()) // Odd: 1,3,5,...
                i += 2
            }
        } else if (selectedId == R.id.radioPrime) {
            for (i in 2..<N) {
                if (isPrime(i)) listData!!.add(i.toString())
            }
        } else if (selectedId == R.id.radioSquare) {
            var i = 1
            while (i * i < N) {
                listData!!.add((i * i).toString())
                i++
            }
        } else if (selectedId == R.id.radioFib) {
            var a = 0
            var b = 1
            while (a < N) {
                listData!!.add(a.toString())
                val temp = a + b
                a = b
                b = temp
            }
        } else if (selectedId == R.id.radioMultiple3) {
            var i = 3
            while (i < N) {
                listData!!.add(i.toString())
                i += 3
            }
        }

        adapter!!.notifyDataSetChanged()
        showList(!listData!!.isEmpty())
    }

    private fun isPrime(num: Int): Boolean {
        if (num < 2) return false
        var i = 2
        while (i <= sqrt(num.toDouble())) {
            if (num % i == 0) return false
            i++
        }
        return true
    }

    private fun isPerfectSquare(num: Int): Boolean {
        val root = sqrt(num.toDouble()).toInt()
        return root * root == num
    }


    private fun showList(hasData: Boolean) {
        listView!!.setVisibility(if (hasData) View.VISIBLE else View.GONE)
        textNoResult!!.setVisibility(if (hasData) View.GONE else View.VISIBLE)
    }
}