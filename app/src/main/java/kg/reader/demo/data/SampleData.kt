package kg.reader.demo.data

// In the real app these come from Supabase tables:
// articles, lemmas + translations, word_forms.



object SampleData {

    val articles = listOf(
        Article(
            title = "Менин үйүм",
            level = "A1",
            text = "Менин атым Айгүл. Мен Бишкекте жашайм. Биздин үйүбүз чоң эмес. " +
                "Үйдө апам, атам жана иним бар. Менин китептерим көп. " +
                "Мен китебимди жакшы көрөм."
        ),
        Article(
            title = "Мектеп",
            level = "A1",
            text = "Бүгүн мен мектепке барам. Мектепте балдар көп. " +
                "Мугалим бизге жаңы китеп берди. " +
                "Сабактан кийин мен досум менен үйгө кайтам."
        ),
        Article(
            title = "Тоолор",
            level = "A2",
            text = "Кыргызстанда тоолор көп. Жайында биз тоого чыгабыз. " +
                "Тоодо суу таза жана муздак. Атамдын аты Асан. " +
                "Ал тоолорду жакшы билет."
        ),
    )

    // Table "lemmas" + "translations": root -> meaning
    val lemmas: Map<String, Lemma> = listOf(
        Lemma("мен", "I", "я"),
        Lemma("ат", "name", "имя"),
        Lemma("бишкек", "Bishkek", "Бишкек"),
        Lemma("жаша", "to live", "жить"),
        Lemma("биз", "we", "мы"),
        Lemma("үй", "house, home", "дом"),
        Lemma("чоң", "big", "большой"),
        Lemma("эмес", "not", "не"),
        Lemma("апа", "mother", "мама"),
        Lemma("ата", "father", "отец"),
        Lemma("жана", "and", "и"),
        Lemma("ини", "younger brother", "младший брат"),
        Lemma("бар", "there is; to go", "есть; идти"),
        Lemma("китеп", "book", "книга"),
        Lemma("көп", "many, a lot", "много"),
        Lemma("жакшы", "good", "хороший"),
        Lemma("көр", "to see (жакшы көр = to love)", "видеть (жакшы көр = любить)"),
        Lemma("бүгүн", "today", "сегодня"),
        Lemma("мектеп", "school", "школа"),
        Lemma("бала", "child", "ребёнок"),
        Lemma("мугалим", "teacher", "учитель"),
        Lemma("жаңы", "new", "новый"),
        Lemma("бер", "to give", "давать"),
        Lemma("сабак", "lesson", "урок"),
        Lemma("кийин", "after", "после"),
        Lemma("дос", "friend", "друг"),
        Lemma("менен", "with", "с"),
        Lemma("кайт", "to return", "возвращаться"),
        Lemma("кыргызстан", "Kyrgyzstan", "Кыргызстан"),
        Lemma("тоо", "mountain", "гора"),
        Lemma("жай", "summer", "лето"),
        Lemma("чык", "to go up, climb", "подниматься"),
        Lemma("суу", "water", "вода"),
        Lemma("таза", "clean", "чистый"),
        Lemma("муздак", "cold", "холодный"),
        Lemma("ал", "he, she, it", "он, она, оно"),
        Lemma("бил", "to know", "знать"),
    ).associateBy { it.root }

    // Table "word_forms": forms the admin already fixed by hand.
    // Used for irregular words and verbs the simple rules don't cover.
    val wordForms: Map<String, String> = mapOf(
        "менин" to "мен",
        "жашайм" to "жаша",
        "көрөм" to "көр",
        "барам" to "бар",
        "балдар" to "бала",
        "кайтам" to "кайт",
        "чыгабыз" to "чык",
        "билет" to "бил",
    )
}
