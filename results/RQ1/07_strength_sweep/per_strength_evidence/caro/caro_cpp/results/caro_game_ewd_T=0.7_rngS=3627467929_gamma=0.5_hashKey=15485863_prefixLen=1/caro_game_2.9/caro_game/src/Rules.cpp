#include "Rules.h"
#include <vector>

// Concrete implementation of the Rules class
class ConcreteRules : public Rules {
private:
    // Store the board state - 0 means empty, 1 means player1, 2 means player2
    std::vector<int> board_;

public:
    ConcreteRules() : board_(9, 0) {}  // Initialize 3x3 board with all zeros
    ~ConcreteRules() override = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    ConcreteRules(const ConcreteRules&) = delete;
    ConcreteRules& operator=(const ConcreteRules&) = delete;
    
    /**
     * Check if there is a winner in the current game state
     * @return true if there is a winning condition, false otherwise
     */
    bool check_win() override {
        // Check rows
        for (int i = 0; i < 9; i += 3) {
            if (board_[i] != 0 && board_[i] == board_[i+1] && board_[i] == board_[i+2]) {
                return true;
            }
        }
        
        // Check columns
        for (int i = 0; i < 3; ++i) {
            if (board_[i] != 0 && board_[i] == board_[i+3] && board_[i] == board_[i+6]) {
                return true;
            }
        }
        
        // Check diagonals
        if (board_[0] != 0 && board_[0] == board_[4] && board_[0] == board_[8]) {
            return true;
        }
        if (board_[2] != 0 && board_[2] == board_[4] && board_[2] == board_[6]) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Set a player's mark at the specified position
     * @param position The position where the mark should be placed (0-8 for a 3x3 board)
     * @param player The player ID (1 or 2)
     * @return true if the mark was successfully placed, false otherwise
     */
    bool set_mark(int position, int player) {
        // Validate position range
        if (position < 0 || position > 8) {
            return false;
        }
        
        // Validate player ID
        if (player != 1 && player != 2) {
            return false;
        }
        
        // Check if position is already occupied
        if (board_[position] != 0) {
            return false;
        }
        
        board_[position] = player;
        return true;
    }
    
    /**
     * Get the current board state
     * @return vector representing the board state
     */
    const std::vector<int>& get_board() const {
        return board_;
    }
};