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
        if (mark_ != 1 && mark_ != 2) {
            throw std::invalid_argument("Player mark must be 1 or 2");
        }
    }

    // Destructor
    ~ConcretePlayer() override = default;

    // Delete copy constructor and assignment operator to prevent copying
    ConcretePlayer(const ConcretePlayer&) = delete;
    ConcretePlayer& operator=(const ConcretePlayer&) = delete;

    // Place a mark at the specified position
    void place_mark(int position) override {
        // In a real implementation, this would place the mark on the board
        // For this exercise, we'll just validate the position
        if (position < 0 || position > 8) {
            throw std::out_of_range("Position must be between 0 and 8");
        }
        // In a real game, we would update the board state here
        // For now, we just validate the input
    }
};

// Factory function to create a player with the given mark
std::unique_ptr<Player> create_player(int mark) {
    return std::make_unique<ConcretePlayer>(mark);
}