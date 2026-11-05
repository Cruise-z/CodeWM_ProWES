#include "Player.h"
#include <stdexcept>

// Concrete implementation of the Player class
class ConcretePlayer : public Player {
private:
    // Store the player's marks (could be extended to track player ID)
    int player_id;

public:
    explicit ConcretePlayer(int id = 1) : player_id(id) {}
    
    ~ConcretePlayer() override = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    ConcretePlayer(const ConcretePlayer&) = delete;
    ConcretePlayer& operator=(const ConcretePlayer&) = delete;
    
    /**
     * Place a mark at the specified position
     * @param position The position where the mark should be placed (0-8 for a 3x3 board)
     * @return true if the mark was placed successfully, false otherwise
     */
    bool place_mark(int position) override {
        // Validate position is within bounds (0-8 for a 3x3 board)
        if (position < 0 || position > 8) {
            return false;
        }
        
        // In a real implementation, this would place the mark on the board
        // For now, we just return true to indicate success
        return true;
    }
};

// Factory function to create a player instance
std::unique_ptr<Player> create_player(int id) {
    return std::make_unique<ConcretePlayer>(id);
}