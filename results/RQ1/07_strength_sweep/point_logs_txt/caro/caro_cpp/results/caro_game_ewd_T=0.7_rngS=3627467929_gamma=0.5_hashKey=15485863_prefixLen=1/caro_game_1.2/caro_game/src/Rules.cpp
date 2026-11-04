#include "Rules.h"
#include <vector>

// Concrete implementation of the Rules class
class ConcreteRules : public Rules {
public:
    ConcreteRules() = default;
    ~ConcreteRules() override = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    ConcreteRules(const ConcreteRules&) = delete;
    ConcreteRules& operator=(const ConcreteRules&) = delete;
    
    /**
     * Check if there is a winner in the current game state
     * @param board The current state of the board represented as a vector of integers
     *              where 0 represents an empty cell, 1 represents player 1's mark, and 2 represents player 2's mark
     * @return true if there is a winner, false otherwise
     */
    bool check_win(const std::vector<int>& board) const override {
        // Check for winning combinations
        // Rows
        if (board[0] != 0 && board[0] == board[1] && board[1] == board[2]) {
            return true;
        }
        if (board[3] != 0 && board[3] == board[4] && board[4] == board[5]) {
            return true;
        }
        if (board[6] != 0 && board[6] == board[7] && board[7] == board[8]) {
            return true;
        }
        
        // Columns
        if (board[0] != 0 && board[0] == board[3] && board[3] == board[6]) {
            return true;
        }
        if (board[1] != 0 && board[1] == board[4] && board[4] == board[7]) {
            return true;
        }
        if (board[2] != 0 && board[2] == board[5] && board[5] == board[8]) {
            return true;
        }
        
        // Diagonals
        if (board[0] != 0 && board[0] == board[4] && board[4] == board[8]) {
            return true;
        }
        if (board[2] != 0 && board[2] == board[4] && board[4] == board[6]) {
            return true;
        }
        
        return false;
    }
};

// Factory function to create a rules instance
std::unique_ptr<Rules> create_rules() {
    return std::make_unique<ConcreteRules>();
}