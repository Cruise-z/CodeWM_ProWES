#include "Player.h"
#include <stdexcept>

// Concrete implementation of the Player class
class ConcretePlayer : public Player {
private:
    // Player ID (1 or 2)
    int player_id;
    
public:
    // Constructor
    explicit ConcretePlayer(int id) : player_id(id) {
        if (id != 1 && id != 2) {
            throw std::invalid_argument("Player ID must be 1 or 2");
        }
    }
    
    // Destructor
    ~ConcretePlayer() override = default;
    
    // Place a mark at the specified position
    bool place_mark(int position) override {
        // In a real implementation, this would interact with the game board
        // For now, we'll just validate the position and return true
        if (position < 0 || position > 8) {
            return false;
        }
        
        // In a real implementation, we would place the mark on the board
        // For now, we just return true to indicate success
        return true;
    }
};

// Factory function to create a player
std::unique_ptr<Player> create_player(int player_id) {
    return std::make_unique<ConcretePlayer>(player_id);
}