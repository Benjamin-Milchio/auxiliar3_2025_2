
package cardtest
import munit.FunSuite

class UnitCardTest extends FunSuite{
  test("Unit Card class constructor") {
    val card1 = new UnitCard("Francotirador",Ranged, 30)
    val card2 = new UnitCard("Ballesta",Siege,20)
    val card3 = new UnitCard("Espadachin",Melee,10)

    assertEquals(card1.name == "Francotirador")
    assertEquals(card1.tipo == Ranged)
    assertEquals(card1.strenght == 30)

    assertEquals(card2.name == "Ballesta")
    assertEquals(card2.tipo == Siege)
    assertEquals(card2.strenght == 20)

    assertEquals(card3.name == "Espadachin")
    assertEquals(card3.tipo == Melee)
    assertEquals(card3.strenght == 10)
  }
  override def beforeEach(context: BeforeEach):Unit= {
  }
}