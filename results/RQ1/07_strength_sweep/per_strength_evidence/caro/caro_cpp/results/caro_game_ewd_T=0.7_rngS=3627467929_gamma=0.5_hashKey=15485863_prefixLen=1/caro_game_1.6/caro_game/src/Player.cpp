#include "Player.h"
#include <stdexcept>

// Simple concrete implementation of Player for testing purposes
class ConcretePlayer : public Player {
private:
    std::vector<char> board;
    
public:
    ConcretePlayer() : board(9, ' ') {}
    
    bool place_mark(std::size_t position) override {
        // Validate position
        if (position >= 9) {
            return false;
        }
        
        // Check if position is already occupied
        if (board[position] != ' ') {
            return false;
        }
        
        // Place the mark (using 'X' as default for simplicity in this test context)
        board[position] = 'X';
        return true;
    }
};