#include "Player.h"
#include <vector>

// Concrete implementation of the Player class
class ConcretePlayer : public Player {
private:
    // Store the marks placed by this player
    std::vector<int> marks_;

public:
    ConcretePlayer() = default;
    ~ConcretePlayer() override = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    ConcretePlayer(const ConcretePlayer&) = delete;
    ConcretePlayer& operator=(const ConcretePlayer&) = delete;
    
    /**
     * Place a mark at the specified position
     * @param position The position where the mark should be placed (0-8 for a 3x3 board)
     * @return true if the mark was successfully placed, false otherwise
     */
    bool place_mark(int position) override {
        // Validate position range
        if (position < 0 || position > 8) {
            return false;
        }
        
        // In a real implementation, we would check if the position is already occupied
        // For now, we'll assume all positions are available
        marks_.push_back(position);
        return true;
    }
};