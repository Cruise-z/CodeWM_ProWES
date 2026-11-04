#include "Rules.h"
#include <vector>

class Rules {
private:
    std::vector<bool> board_positions;  // Tracks which positions are marked

public:
    Rules() : board_positions(9, false) {}  // Initialize 9 positions as unmarked
    
    // Check if there is a winner on the board
    bool check_win() const {
        // Check rows
        for (int i = 0; i < 9; i += 3) {
            if (board_positions[i] && board_positions[i+1] && board_positions[i+2]) {
                return true;
            }
        }
        
        // Check columns
        for (int i = 0; i < 3; i++) {
            if (board_positions[i] && board_positions[i+3] && board_positions[i+6]) {
                return true;
            }
        }
        
        // Check diagonals
        if (board_positions[0] && board_positions[4] && board_positions[8]) {
            return true;
        }
        if (board_positions[2] && board_positions[4] && board_positions[6]) {
            return true;
        }
        
        return false;
    }
    
    // Update board positions when a player places a mark
    void update_board(int position) {
        if (position >= 0 && position < 9) {
            board_positions[position] = true;
        }
    }
};