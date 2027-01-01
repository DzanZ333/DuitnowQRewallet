package com.example.duitnowwallet.data.parser

object EmvCoQrParser {
    data class ParsedQr(
        val merchantName: String?,
        val accountInfo: Map<String, String>,
        val rawPayload: String
    )

    fun parse(payload: String): ParsedQr {
        val fields = mutableMapOf<String, String>()
        var i = 0
        while (i + 4 <= payload.length) {
            val tag = payload.substring(i, i + 2)
            val len = payload.substring(i + 2, i + 4).toIntOrNull() ?: break
            if (i + 4 + len > payload.length) break
            val value = payload.substring(i + 4, i + 4 + len)
            fields[tag] = value
            i += 4 + len
        }
        val merchantName = fields["59"]
        val accountInfo = fields.filterKeys { it.toIntOrNull() in 26..51 }
        return ParsedQr(merchantName, accountInfo, payload)
    }
}
