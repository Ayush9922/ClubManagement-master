package me.riddhimanadib.formmaster.model

class FormElement : FormObject() {

    var type: Int = 0
    var title: String? = null
    var hint: String? = null
    private var internalValue: String? = null

    fun setType(type: Int): FormElement {
        this.type = type
        return this
    }

    fun setTitle(title: String?): FormElement {
        this.title = title
        return this
    }

    fun setHint(hint: String?): FormElement {
        this.hint = hint
        return this
    }

    fun setValue(value: String?): FormElement {
        this.internalValue = value
        return this
    }

    fun getValue(): String {
        return internalValue ?: ""
    }

    companion object {
        const val TYPE_EDITTEXT_TEXT_SINGLELINE = 1
        const val TYPE_EDITTEXT_TEXT_MULTILINE = 2
        const val TYPE_PICKER_DATE = 3

        @JvmStatic
        fun createInstance(): FormElement {
            return FormElement()
        }
    }
}
