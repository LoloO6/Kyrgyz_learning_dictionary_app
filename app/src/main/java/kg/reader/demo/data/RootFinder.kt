package kg.reader.demo.data

// Finds the root of a Kyrgyz word form.
// Order: 1) saved forms (word_forms)  2) word is already a root
//        3) cut known endings from the right, undo б→п / г→к, check the lemma list.


object RootFinder {

    private val SUFFIXES = listOf(
        // plural
        "лар", "лер", "лор", "лөр", "дар", "дер", "дор", "дөр", "тар", "тер", "тор", "төр",
        // possessive
        "ым", "им", "ум", "үм", "м", "ың", "иң", "уң", "үң", "ң",
        "ы", "и", "у", "ү", "сы", "си", "су", "сү",
        "ыбыз", "ибиз", "убуз", "үбүз", "быз", "биз", "буз", "бүз",
        "ын", "ин", "ун", "үн",
        // locative (in/at)
        "да", "де", "до", "дө", "та", "те", "то", "тө",
        // ablative (from)
        "дан", "ден", "дон", "дөн", "тан", "тен", "тон", "төн", "нан", "нен", "нон", "нөн",
        // dative (to)
        "га", "ге", "го", "гө", "ка", "ке", "ко", "кө", "на", "не", "но", "нө",
        // accusative
        "ны", "ни", "ну", "нү", "ды", "ди", "ду", "дү", "ты", "ти", "ту", "тү", "н",
        // genitive (of)
        "нын", "нин", "нун", "нүн", "дын", "дин", "дун", "дүн", "тын", "тин", "тун", "түн",
    ).sortedByDescending { it.length } // try longer endings first

    private data class Candidate(val stem: String, val cut: List<String>)

    fun find(word: String): WordResult {
        val w = word.lowercase()

        SampleData.wordForms[w]?.let { root ->
            return WordResult(word, SampleData.lemmas[root], "Saved form (word_forms): $w → $root")
        }
        SampleData.lemmas[w]?.let {
            return WordResult(word, it, "The word itself is a root")
        }

        var level = listOf(Candidate(w, emptyList()))
        repeat(4) { // at most 4 endings stacked
            val next = mutableListOf<Candidate>()
            for (c in level) {
                for (s in SUFFIXES) {
                    if (!c.stem.endsWith(s) || c.stem.length - s.length < 2) continue
                    val stem = c.stem.dropLast(s.length)
                    val cut = listOf(s) + c.cut
                    val parts = cut.joinToString(" + ")

                    SampleData.lemmas[stem]?.let {
                        return WordResult(word, it, "Endings cut: $stem + $parts")
                    }
                    val restored = undoSoundChange(stem)
                    if (restored != null) {
                        SampleData.lemmas[restored]?.let {
                            return WordResult(
                                word, it,
                                "Endings cut: $stem + $parts, then ${stem.last()}→${restored.last()} gives $restored"
                            )
                        }
                    }
                    next += Candidate(stem, cut)
                }
            }
            level = next
        }
        return WordResult(word, null, "No root found. In the full app the admin adds it once.")
    }

    // Before a vowel ending, final п becomes б and к becomes г (китеп → китеби).
    private fun undoSoundChange(stem: String): String? = when (stem.last()) {
        'б' -> stem.dropLast(1) + "п"
        'г' -> stem.dropLast(1) + "к"
        else -> null
    }
}
