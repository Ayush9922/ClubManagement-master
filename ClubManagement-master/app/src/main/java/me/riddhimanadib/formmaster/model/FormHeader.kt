package me.riddhimanadib.formmaster.model

class FormHeader : FormObject() {
    var title: String? = null

    fun setTitle(title: String?): FormHeader {
        this.title = title
        return this
    }

    companion object {
        @JvmStatic
        fun createInstance(): FormHeader {
            return FormHeader()
        }
    }
}
