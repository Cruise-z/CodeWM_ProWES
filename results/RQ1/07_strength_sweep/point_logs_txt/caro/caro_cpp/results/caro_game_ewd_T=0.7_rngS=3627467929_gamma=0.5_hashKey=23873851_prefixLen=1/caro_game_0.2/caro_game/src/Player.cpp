#include "Player.h"
#include <stdexcept>

// Concrete implementation of the Player class
class ConcretePlayer : public Player {
private:
    // Store the marks placed by this player
    // Using a simple array to track positions (assuming a 3x3 board)
    // In a real implementation, this would be more sophisticated
    static constexpr int BOARD_SIZE = 9;
    bool marks[BOARD_SIZE] = {false};  // Track which positions are marked

public:
    ConcretePlayer() = default;
    ~ConcretePlayer() override = default;
    
    // Place a mark at the specified position
    void place_mark(int position) override {
        // Validate position
        if (position < 0 || position >= BOARD_SIZE) {
            throw std::out_of_range("Position must be between 0 and " + 
                                  std::to_string(BOARD_SIZE - 1));
        }
        
        // Mark the position
        marks[position] = true;
    }
};