#include "Player.h"
#include <vector>
#include <algorithm>

/**
 * Concrete implementation of the Player class for Tic Tac Toe
 * This class manages player moves and maintains the player's marks on the board
 */
class ConcretePlayer : public Player {
private:
    // Store the marks placed by this player
    std::vector<int> marks;
    
public:
    ConcretePlayer() = default;
    ~ConcretePlayer() override = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    ConcretePlayer(const ConcretePlayer&) = delete;
    ConcretePlayer& operator=(const ConcretePlayer&) = delete;
    
    /**
     * Place a mark at the specified position
     * @param position The position where the mark should be placed (0-8 for a 3x3 board)
     * @return true if the move was valid, false otherwise
     */
    bool place_mark(int position) override {
        // Validate position is within board bounds
        if (position < 0 || position > 8) {
            return false;
        }
        
        // Check if position is already occupied
        if (std::find(marks.begin(), marks.end(), position) != marks.end()) {
            return false;
        }
        
        // Place the mark
        marks.push_back(position);
        return true;
    }
    
    /**
     * Get all marks placed by this player
     * @return vector containing all positions where this player has placed marks
     */
    const std::vector<int>& get_marks() const {
        return marks;
    }
};