#include "Player.h"
#include <stdexcept>

// Concrete implementation of the Player class
class ConcretePlayer : public Player {
private:
    // Store the player's mark (1 for player1, 2 for player2)
    int mark_;

public:
    // Constructor that takes the player's mark
    explicit ConcretePlayer(int mark) : mark_(mark) {
        if (mark != 1 && mark != 2) {
            throw std::invalid_argument("Player mark must be either 1 or 2");
        }
    }

    // Destructor
    ~ConcretePlayer() override = default;

    // Delete copy constructor and assignment operator to prevent copying
    ConcretePlayer(const ConcretePlayer&) = delete;
    ConcretePlayer& operator=(const ConcretePlayer&) = delete;

    // Implementation of place_mark method
    void place_mark(int position) override {
        // In a real implementation, this would place a mark on the board
        // For now, we'll just validate the position
        if (position < 0 || position > 8) {
            throw std::out_of_range("Position must be between 0 and 8");
        }
        // In a real implementation, we would update the board state here
        // For this exercise, we're just validating inputs
    }

    // Getter for the player's mark
    int get_mark() const {
        return mark_;
    }
};

// Implementation of the base Player class interface
// Since Player is an abstract class, we provide a factory function to create instances
std::unique_ptr<Player> create_player(int mark) {
    return std::make_unique<ConcretePlayer>(mark);
}