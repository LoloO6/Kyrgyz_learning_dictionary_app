package kg.reader.demo.data

import kotlinx.coroutines.delay

// REPOSITORY: the only place that knows where data comes from.
// ViewModels use this interface, so the backend can change without touching the screens.
interface ReaderRepository {
    suspend fun getArticles(): List<Article>
    suspend fun findRoot(word: String): WordResult
}

/** Version 1: everything is inside the app, no internet needed. */
class LocalReaderRepository : ReaderRepository {

    override suspend fun getArticles(): List<Article> {
        delay(2500) // keeps the loading screen visible; remove when real loading is added
        return SampleData.articles
    }

    override suspend fun findRoot(word: String): WordResult = RootFinder.find(word)
}

/**
 * The one repository the whole app uses.
 * Later: write SupabaseReaderRepository and change only this line.
 */
object AppData {
    val repository: ReaderRepository = LocalReaderRepository()
}
