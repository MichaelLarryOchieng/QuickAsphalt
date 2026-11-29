fun main(args: Array<String>) {
    val clickListener = ClickListener()

    val loginButton = Button("Login", 1232, clickListener)
    val signUpButton = Button("Sign Up", 23423,) // Missing third argument in image
}

class Button(val text: String, val id: Int, onClickListener: OnClickListener)

class ClickListener() : OnClickListener {
    override fun onClick() {

    }fun main() {

    }

    class App : A by FirstDelegate(), B by SecondDelegate() {
        override fun print() {

        }

        override fun print2() {

        }
    }

    interface A {
        fun print()
    }

    interface B {
        fun print2()
    }

    open class FirstDelegate : A {
        override fun print() {

        }
    }
}

interface OnClickListener {
    fun onClick()
}