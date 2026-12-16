package kg.reader.demo

import kg.reader.demo.data.RootFinder
import kg.reader.demo.data.SampleData
import org.junit.Assert.assertEquals
import org.junit.Test

class RootFinderTest {

    private fun root(word: String) = RootFinder.find(word).lemma?.root

    @Test
    fun findsRoots() {
        val expected = mapOf(
            "Мектепте" to "мектеп", "китептерим" to "китеп", "китебимди" to "китеп",
            "үйүбүз" to "үй", "Атамдын" to "ата", "атым" to "ат", "иним" to "ини",
            "Жайында" to "жай", "тоолорду" to "тоо", "балдар" to "бала", "билет" to "бил",
        )
        expected.forEach { (word, root) -> assertEquals(word, root, root(word)) }
    }

    @Test
    fun onlyNamesHaveNoRoot() {
        val missing = SampleData.articles
            .flatMap { it.text.split(Regex("[^\\p{L}]+")) }
            .filter { it.isNotEmpty() && root(it) == null }
        assertEquals(listOf("Айгүл", "Асан"), missing)
    }
}
