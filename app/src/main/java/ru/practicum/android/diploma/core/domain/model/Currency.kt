package ru.practicum.android.diploma.core.domain.model

enum class Currency(val code: String) {
    RUB("RUB"),
    RUR("RUR"),
    USD("USD"),
    EUR("EUR"),
    KZT("KZT"),
    UAH("UAH"),
    AZN("AZN"),
    UZS("UZS"),
    GEL("GEL"),
    KGT("KGT"),
    BYR("BYR"),
    BYN("BYN");

    companion object {
        fun fromCode(code: String?): Currency? {
            return code?.uppercase()?.let { upperCode ->
                entries.firstOrNull { it.code == upperCode }
            }
        }
    }
}
