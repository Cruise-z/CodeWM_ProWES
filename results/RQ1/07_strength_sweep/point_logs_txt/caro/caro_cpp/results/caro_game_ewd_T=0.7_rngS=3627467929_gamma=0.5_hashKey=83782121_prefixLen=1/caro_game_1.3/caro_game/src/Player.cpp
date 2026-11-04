#include "Player.h"
#include <vector>
#include <algorithm>

/**
 * Concrete implementation of the Player class for Tic Tac Toe
 * This class manages the player's marks on the board
 */
class TicTacToePlayer : public Player {
private:
    // Store the positions where this player has placed marks
    std::vector<int> marked_positions;
    
public:
    TicTacToePlayer() = default;
    ~TicTacToePlayer() override = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    TicTacToePlayer(const TicTacToePlayer&) = delete;
    TicTacToePlayer& operator=(const TicTacToePlayer&) = delete;
    
    /**
     * Place a mark at the specified position
     * @param position The position where the mark should be placed (0-8 for a 3x3 board)
     * @return true if the move was valid, false otherwise
     */
    bool place_mark(int position) override {
        // Validate position range
        if (position < 0 || position > 8) {
            return false;
        }
        
        // Check if position is already occupied
        if (std::find(marked_positions.begin(), marked_positions.end(), position) 
            != marked_positions.end()) {
            return false;
        }
        
        // Place the mark
        marked_positions.push_back(position);
        return true;
    }
    
    /**
     * Get all positions where this player has placed marks
     * @return vector of positions
     */
    const std::vector<int>& get_marked_positions() const {
        return marked_positions;
    }
};