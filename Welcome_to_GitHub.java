import java.time.LocalDate;
import java.time.Month;

public class Welcome_to_GitHub {
    
    public static void main(String[] args) {
        // Display Republic Day greeting
        displayRepublicDayGreeting();
        System.out.println();
        
        // Display information about Republic Day
        displayRepublicDayInfo();
        System.out.println();
        
        // Display national symbols
        displayNationalSymbols();
        System.out.println();
        
        // Display a patriotic message
        displayPatrioticMessage();
    }
    
    public static void displayRepublicDayGreeting() {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║          🇮🇳 HAPPY REPUBLIC DAY 2026! 🇮🇳                  ║");
        System.out.println("║                    (26th January 2026)                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
    
    public static void displayRepublicDayInfo() {
        System.out.println("📅 REPUBLIC DAY INFORMATION:");
        System.out.println("─────────────────────────────────────────────────────────────");
        System.out.println("Date        : 26th January");
        System.out.println("Year        : 2026");
        System.out.println("Significance: Adoption of Indian Constitution");
        System.out.println("Year Adopted: 1950");
        System.out.println("Days Observed: Dr. Rajendra Prasad became the first President");
        System.out.println("─────────────────────────────────────────────────────────────");
    }
    
    public static void displayNationalSymbols() {
        System.out.println("🏛️ INDIAN NATIONAL SYMBOLS:");
        System.out.println("─────────────────────────────────────────────────────────────");
        System.out.println("National Flag    : Tricolor - Orange, White, Green");
        System.out.println("National Anthem  : Jana Gana Mana");
        System.out.println("National Emblem  : Ashoka Chakra");
        System.out.println("National Animal  : Bengal Tiger");
        System.out.println("National Bird    : Indian Peacock");
        System.out.println("─────────────────────────────────────────────────────────────");
    }
    
    public static void displayPatrioticMessage() {
        System.out.println("💚 MESSAGE:");
        System.out.println("─────────────────────────────────────────────────────────────");
        System.out.println("\"Jai Hind\" - Let's celebrate the spirit of unity,");
        System.out.println("diversity, and democracy that makes India great!");
        System.out.println("Together, we build a stronger tomorrow.");
        System.out.println("─────────────────────────────────────────────────────────────");
    }
}
