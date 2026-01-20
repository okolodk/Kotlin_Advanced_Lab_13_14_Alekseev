class Library<T> {
    val items = mutableListOf<T>()
}
data class Book (
    val title: String ,
    val author: String ,
    val year: Int ,
    val isbn: String,
)
data class  Magazine (
    val title : String,
    val issue : Int ,
    val month : String,
)
data class DVD(
    val title: String,
    val director: String ,
    val duration: Int,
)
sealed class LibraryItem {
    data class BookItem(val book: Book) : LibraryItem()
    data class  MagazineItem(val magazine: Magazine) : LibraryItem()
    data class DVDItem(val dvd: DVD) : LibraryItem()
}
fun  filterByYear(books : List<Book>, year : Int) : List<Book> {
    return  books.filter { it.year == year }
}
fun sortByTitle(items : List<LibraryItem>) : List<LibraryItem> {
    return  items.sortedBy { item ->
        when (item) {
            is LibraryItem.BookItem -> item.book.title
            is LibraryItem.DVDItem -> item.dvd.title
            is LibraryItem.MagazineItem -> item.magazine.title
        }
    }
}
fun groupByAuthor(books : List<Book>) : Map<String, List<Book>> {
    return books.groupBy { it.author }
}
fun calculateTotalDuration(dvd : List<DVD>) : Int {
    return  dvd.fold(0) {total, dvd -> total + dvd.duration}
}