#include "Player.h"
#include <stdexcept>

// Concrete implementation of the Player class
class ConcretePlayer : public Player {
private:
    // Store the player's mark (1 for player1, 2 for player2)
    int mark;

public:
    // Constructor to initialize the player with a specific mark
    explicit ConcretePlayer(int player_mark) : mark(player_mark) {
        if (player_mark != 1 && player_mark != 2) {
            throw std::invalid_argument("Player mark must be either 1 or 2");
        }
    }

    // Destructor
    ~ConcretePlayer() override = default;

    // Delete copy constructor and assignment operator to prevent copying
    ConcretePlayer(const ConcretePlayer&) = delete;
    ConcretePlayer& operator=(const ConcretePlayer&) = delete;

    // Place a mark at the specified position
    void place_mark(int position) override {
        // In a real implementation, this would update the board state
        // For now, we just validate the position
        if (position < 0 || position > 8) {
            throw std::out_of_range("Position must be between 0 and 8");
        }
        // In a real game, this would place the mark on the board
        // For this exercise, we're just validating the input
    }
};

// Factory function to create a player with the specified mark
std::unique_ptr<Player> create_player(int mark) {
    return std::make_unique<ConcretePlayer>(mark);
}