package campalans.m8.customview2025

import android.content.Context
import android.graphics.PorterDuff
import android.text.Editable
import android.text.InputFilter
import android.text.TextWatcher
import android.util.AttributeSet
import android.view.View
import android.widget.EditText
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import java.util.regex.Pattern


class DNI(context: Context, attrs: AttributeSet) : RelativeLayout(context, attrs),
    TextWatcher {


    var successColor: Int
    var errorColor: Int

    lateinit var tvErrorCode: TextView
    lateinit var etDNI: EditText

    lateinit var CustomView:View

    init {
        inflate(context, R.layout.dni, this)

        tvErrorCode = findViewById<TextView>(R.id.tvErrorCode)
        etDNI = findViewById<EditText>(R.id.etDNI)

        val attributes = context.obtainStyledAttributes(attrs, R.styleable.DNI)
        tvErrorCode.text = attributes.getString(R.styleable.DNI_textError)
        errorColor = attributes.getColor(R.styleable.DNI_underlineErrorColorDNI, ContextCompat.getColor(context, R.color.green))
        successColor = attributes.getColor(R.styleable.DNI_underlineSuccessColorDNI, ContextCompat.getColor(context, R.color.red))
        attributes.recycle()
        etDNI.filters = arrayOf(InputFilter.LengthFilter(9))
        etDNI.addTextChangedListener(this)
    }

    override fun afterTextChanged(s: Editable?) {
    }

    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
    }

    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {


        val pattern = Pattern.compile("^[0-9]{8}[A-Za-z]$")
        val matcher = pattern.matcher(s.toString())
        val valid = matcher.matches()
        if (valid) {
            tvErrorCode.visibility = View.INVISIBLE
            etDNI.background.setColorFilter(successColor, PorterDuff.Mode.SRC_IN)
        } else {
            tvErrorCode.visibility = View.VISIBLE
            etDNI.background.setColorFilter(errorColor, PorterDuff.Mode.SRC_IN)
        }
    }
}