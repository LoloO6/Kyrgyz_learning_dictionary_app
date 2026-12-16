package kg.reader.demo.data

// MODEL: plain data. No screens and no logic here.

data class Article(val title: String, val level: String, val text: String)

data class Lemma(val root: String, val en: String, val ru: String)

/** What we know about a tapped word. lemma is null when no root was found. */
data class WordResult(val form: String, val lemma: Lemma?, val how: String)
