package cardtest
import munit.FunSuite


class WeatherCardTest extends FunSuite{
  test("Weather Card class constructor"){
    val card1 = new WeatherCard("Tormenta de nieve","Reduce la fuerza en 1 a Melee")
    assertEquals(card1.name == "Tormenta de nieve")
    assertEquals(card1.effect.contais == Melee )
  }

  override def beforeEach(context: BeforeEach):Unit= {
  }
}