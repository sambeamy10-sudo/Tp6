package ticketmachine;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


class TicketMachineTest {


   private static final int PRICE = 50; // Une constante


   private TicketMachine machine; // l'objet à tester


   @BeforeEach
   public void setUp() {
       machine = new TicketMachine(PRICE); // On initialise l'objet à tester
   }


   @Test
   // On vérifie que le prix affiché correspond au paramètre passé lors de
   // l'initialisation
   // S1 : le prix affiché correspond à l’initialisation.
   void priceIsCorrectlyInitialized() {
       // Paramètres : valeur attendue, valeur effective, message si erreur
       assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
   }


   @Test
   // S2 : la balance change quand on insère de l’argent
   void insertMoneyChangesBalance() {
       // GIVEN : une machine vierge (initialisée dans @BeforeEach)
       // WHEN On insère de l'argent
       machine.insertMoney(10);
       machine.insertMoney(20);
       // THEN La balance est mise à jour, les montants sont correctement additionnés
       assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
   }


   @Test
   // S3 : on n'imprime pas le ticket si le montant inséré est insuffisant
   void notEnoughMoneyNoTicket() {
       // GIVEN : on insère moins que le prix
       machine.insertMoney(PRICE - 1);
       // WHEN / THEN : l'impression doit échouer
       assertFalse(machine.printTicket(), "Le ticket ne doit pas être imprimé");
   }


   @Test
   // S4 : on imprime le ticket si le montant inséré est suffisant
   void enoughMoneyPrintsTicket() {
       // GIVEN : on insère exactement le prix
       machine.insertMoney(PRICE);
       // WHEN / THEN : l'impression doit réussir
       assertTrue(machine.printTicket(), "Le ticket doit être imprimé");
   }


   @Test
   // S5 : quand on imprime un ticket la balance est décrémentée du prix du ticket
   void printingDecrementsBalance() {
       // GIVEN : on insère plus que le prix
       machine.insertMoney(PRICE + 30);
       // WHEN : on imprime un ticket
       machine.printTicket();
       // THEN : il reste 30 centimes dans la balance
       assertEquals(30, machine.getBalance(), "La balance doit être décrémentée du prix");
   }


   @Test
   // S6 : le montant collecté est mis à jour quand on imprime un ticket (pas avant)
   void totalUpdatedOnlyWhenTicketPrinted() {
       // GIVEN : on insère le prix
       machine.insertMoney(PRICE);
       // THEN : rien n'est encore collecté
       assertEquals(0, machine.getTotal(), "Le total ne doit pas changer à l'insertion");
       // WHEN : on imprime un ticket
       machine.printTicket();
       // THEN : le prix est collecté
       assertEquals(PRICE, machine.getTotal(), "Le total doit augmenter à l'impression");
   }


   @Test
   // S7 : refund() rend correctement la monnaie
   void refundReturnsBalance() {
       // GIVEN : on insère 30 centimes
       machine.insertMoney(10);
       machine.insertMoney(20);
       // WHEN / THEN : on récupère bien 30 centimes
       assertEquals(10 + 20, machine.refund(), "La monnaie n'est pas correctement rendue");
   }


   @Test
   // S8 : refund() remet la balance à zéro
   void refundResetsBalance() {
       // GIVEN : on insère 30 centimes
       machine.insertMoney(30);
       // WHEN : on demande le remboursement
       machine.refund();
       // THEN : la balance est à zéro
       assertEquals(0, machine.getBalance(), "La balance doit être remise à zéro");
   }


   @Test
   // S9 : on ne peut pas insérer un montant négatif
   void cannotInsertNegativeAmount() {
       // WHEN / THEN : insérer un montant négatif provoque une exception
       assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-1),
               "Un montant négatif doit être refusé");
   }


   @Test
   // S10 : on ne peut pas créer de machine qui délivre des tickets dont le prix est négatif
   void cannotCreateMachineWithNegativePrice() {
       // WHEN / THEN : créer une machine avec un prix négatif provoque une exception
       assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-1),
               "Un prix négatif doit être refusé");
   }


}
