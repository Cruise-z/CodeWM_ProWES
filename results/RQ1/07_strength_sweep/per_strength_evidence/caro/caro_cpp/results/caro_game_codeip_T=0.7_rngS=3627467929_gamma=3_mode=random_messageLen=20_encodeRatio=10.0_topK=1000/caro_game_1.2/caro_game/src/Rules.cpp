#include "Rules.h"
#include <vector>

// Concrete implementation of the Rules class
class ConcreteRules : public Rules {
public:
    // Default constructor
    ConcreteRules() = default;
    
    // Destructor
    ~ConcreteRules() override = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    ConcreteRules(const ConcreteRules&) = delete;
    ConcreteRules& operator=(const ConcreteRules&) = delete;
    
    // Check if there is a winner on the board
    bool check_win(const std::vector<int>& board) const override {
        // Check rows
        for (int i = 0; i < 9; i += 3) {
            if (board[i] != 0 && board[i] == board[i+1] && board[i] == board[i+2]) {
                return true;
            }
        }
        
        // Check columns
        for (int i = 0; i < 3; ++i) {
            if (board[i] != 0 && board[i] == board[i+3] && board[i] == board[i+6]) {
                return true;
            }
        }
        
        // Check diagonals
        if (board[0] != 0 && board[0] == board[4] && board[0] == board[8]) {
            return true;
        }
        if (board[2] != 0 && board[2] == board[4] && board[2] == board[6]) {
            return true;
        }
        
        return false;
    }
    
    // Check if the game is a draw
    bool check_draw(const std::vector<int>& board) const override {
        // Check if there are any empty positions left
        for (int cell : board) {
            if (cell == 0) {
                return false;
            }
        }
        
        // If no empty positions and no winner, it's a draw
        return !check_win(board);
    }
};

// Factory function to create rules
std::unique_ptr<Rules> create_rules() {
    return std::make_unique<ConcreteRules>();
}