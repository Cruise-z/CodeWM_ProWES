#include "Rules.h"
#include <vector>
#include <algorithm>

// Concrete implementation of the Rules class
class ConcreteRules : public Rules {
private:
    // Track the board state - 0 = empty, 1 = player1, 2 = player2
    std::vector<int> board;
    
public:
    ConcreteRules() : board(9, 0) {}
    ~ConcreteRules() override = default;
    
    // Check if there is a winner in the current game state
    bool check_win() const override {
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
    
    // Place a mark for a player at the specified position
    void place_mark(int position, int player_id) {
        if (position >= 0 && position < 9) {
            board[position] = player_id;
        }
    }
    
    // Get the current board state
    const std::vector<int>& get_board() const {
        return board;
    }
    
    // Reset the board
    void reset_board() {
        std::fill(board.begin(), board.end(), 0);
    }
};