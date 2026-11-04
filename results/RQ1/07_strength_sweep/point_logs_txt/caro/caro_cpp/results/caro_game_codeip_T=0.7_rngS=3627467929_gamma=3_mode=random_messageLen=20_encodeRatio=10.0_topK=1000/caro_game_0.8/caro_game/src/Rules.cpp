#include "Rules.h"
#include <vector>

// Concrete implementation of the Rules class
class ConcreteRules : public Rules {
public:
    ConcreteRules() = default;
    
    bool check_win(const std::vector<int>& board) const override {
        // Define winning combinations for a 3x3 board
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
    
    bool check_draw(const std::vector<int>& board) const override {
        // Check if all positions are filled (no zeros left)
        for (int cell : board) {
            if (cell == 0) {
                return false; // There's an empty cell, so it's not a draw yet
            }
        }
        
        // If we reach here, all cells are filled
        // Check if there's a winner (if there's a winner, it's not a draw)
        return !check_win(board);
    }
};

// Factory function to create rules
std::unique_ptr<Rules> create_rules() {
    return std::make_unique<ConcreteRules>();
}