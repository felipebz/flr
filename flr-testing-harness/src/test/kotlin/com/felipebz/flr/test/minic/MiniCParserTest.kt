//
// SPDX-FileCopyrightText: 2021 Felipe Zorzo
// SPDX-License-Identifier: LGPL-3.0-or-later
//

package com.felipebz.flr.test.minic

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

class MiniCParserTest {

    @Test
    fun aResourceThatDoesNotExistRaisesAnAssertionError() {
        assertThatThrownBy { MiniCParser.parseFile("/minic/absent_sample.mc") }
            .isInstanceOf(AssertionError::class.java)
            .hasMessage("The file \"/minic/absent_sample.mc\" does not exist.")
    }

    @Test
    fun aResourceIsParsed() {
        assertThat(MiniCParser.parseFile("/minic/parsed_sample.mc").tokens).isNotEmpty()
    }
}
