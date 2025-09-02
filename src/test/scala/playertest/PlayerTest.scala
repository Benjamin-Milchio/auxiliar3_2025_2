package playertest
import munit.FunSuite


class PlayerTest extends FunSuite{
  val card1 = new UnitCard("Francotirador",Distancia,30)
  val card2 = new WeatherCard("Escarcha Mordiente",EscarchaMordiente)
  test("player class constructor") {
    val player1 = new Player("Diego",SeccionTablero1,2,Array(card1,card2))
    assertEquals(player1.name == "Diego")
    assertEquals(player1.boardsection == SeccionTablero1)
    assertEquals(player1.gems == 2)
    assertEquals(player1.deck == Array(card1,card2))
    assertEquals(player1.hand == Array())
  }
  test("draw cards"){
    val player1 = new Player("Nico",SeccionTablero1,23,Array(card1,card2))
    val player2 = new Player("Diego",SeccionTablero2,2,Array(card1,card2,____________,card25))
    val player3 = new Player("Cote",SeccionTablero3,389, Array(card1,card2,_____,card25))
    
    assertEquals(player1.drawcards(5) == "No puedes sacar 5 cartas de un mazo de 2")
    player1.drawcards(1)
    assertEquals(player1.deck == Array(card2))
    assertEquals(player1.hand == Array(card1))

    player1.drawcards(1)
    assertEquals(player1.deck == Array())
    assertEquals(player1.hand == Array(card1,card2))

    player2.drawcards(8)
    assertEquals(player2.drawcards(3) == "Solo puedes tener un máximo de 10 cartas por turno")

    player3.drawcards(10)
    assertEquals(player3.drawcards(4) == "Despues la primera ronda solo podrás robar 3 cartas por turno")
  }

  override def beforeEach(context: BeforeEach):Unit= {
  }
}