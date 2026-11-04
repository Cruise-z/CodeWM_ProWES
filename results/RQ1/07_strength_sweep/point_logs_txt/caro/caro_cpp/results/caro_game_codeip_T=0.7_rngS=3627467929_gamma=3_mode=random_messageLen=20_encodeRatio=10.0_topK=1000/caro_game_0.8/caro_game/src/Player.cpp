#include "Player.h"
#include <stdexcept>

// Concrete implementation of the Player class
class ConcretePlayer : public Player {
private:
    int player_id_;  // 1 or 2 to represent player1 or player2

public:
    explicit ConcretePlayer(int player_id) : player_id_(player_id) {
        if (player_id != 1 && player_id != 2) {
            throw std::invalid_argument("Player ID must be either 1 or 2");
        }
    }
    
    void place_mark(int position) override {
        // In a real implementation, this would place a mark on the board
        // For now, we just validate the position
        if (position < 0 || position > 8) {
            throw std::out_of_range("Position must be between 0 and 8");
        }
        // In a full implementation, we would update the board state here
    }
};

// Factory function to create players
std::unique_ptr<Player> create_player(int player_id) {
    return std::make_unique<ConcretePlayer>(player_id);
}