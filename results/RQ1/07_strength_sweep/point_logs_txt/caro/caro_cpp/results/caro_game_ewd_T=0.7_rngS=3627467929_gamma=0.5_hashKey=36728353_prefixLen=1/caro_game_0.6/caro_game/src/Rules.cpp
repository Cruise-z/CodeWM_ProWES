#include "Rules.h"
#include "Player.h"
#include <vector>

class Rules {
private:
    std::vector<bool> board;  // Tracks the state of the board (9 positions)

public:
    Rules() : board(9, false) {}  // Initialize 9 positions as unmarked
    
    // Check if there is a winner
    bool check_win() const {
        // Check rows
        for (int i = 0; i < 9; i += 3) {
            if (board[i] && board[i+1] && board[i+2]) {
                return true;
            }
        }
        
        // Check columns
        for (int i = 0; i < 3; i++) {
            if (board[i] && board[i+3] && board[i+6]) {
                return true;
            }
        }
        
        // Check diagonals
        if (board[0] && board[4] && board[8]) {
            return true;
        }
        if (board[2] && board[4] && board[6]) {
            return true;
        }
        
        return false;
    }
    
    // Set a position as marked (used by Player)
    void set_position_marked(int position) {
        if (position >= 0 && position < 9) {
            board[position] = true;
        }
    }
    
    // Check if a position is marked
    bool is_position_marked(int position) const {
        if (position >= 0 && position < 9) {
            return board[position];
        }
        return false;
    }
};