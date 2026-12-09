package com.example.practice_4.data.mainScreen

internal data class MainScreenUiState(
    val searchValue: String
) {
    companion object {
        /**
         * [empty] метод нужен, потому что скорее всего тебе придется запихать этот uiState внутрь
         * [kotlinx.coroutines.flow.MutableStateFlow], а он требует что бы у него было первоначальное значение
         *
         * То есть в ViewModel у тебя будет выглядеть код вот так:
         * ```kotlin
         * private val _uiState = MutableStateFlow(MainScreebUiState.empty())
         * val uiState = _uiState.asStateFlow()
         * ```
         *
         * вместо
         * ```kotlin
         * private val _uiState = MutableStateFlow(MainScreenUiState(searchValue = ""))
         * ```
         * в данном случае это не критично, но теперь представь что у тебя внутри UiState лежит 20 полей)
         * то есть тебе придется каждый раз делать вот так:
         * ```kotlin
         * private val _uiState = MutableStateFlow(SomeUiState(field1 = "", field2 = "", field3 = "", field4 = "", ...))
         * ```
         */
        fun empty() = MainScreenUiState(
            searchValue = ""
        )
    }
}