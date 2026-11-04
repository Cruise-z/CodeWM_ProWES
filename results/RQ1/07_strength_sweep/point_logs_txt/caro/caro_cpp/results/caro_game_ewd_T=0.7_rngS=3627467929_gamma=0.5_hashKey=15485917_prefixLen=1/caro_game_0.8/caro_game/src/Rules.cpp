#include "Rules.h"

// Concrete implementation of Rules for Tic Tac Toe
class TicTacToeRules : public Rules {
private:
    // 3x3 board represented as a flat array
    // 0 = empty, 1 = X, 2 = O
    int board[9] = {0};

public:
    // Default constructor
    TicTacToeRules() = default;
    
    // Destructor
    ~TicTacToeRules() override = default;
    
    // Check if there is a winner
    bool check_win() override {
        // Check rows
        for (int i = 0; i < 9; i += 3) {
            if (board[i] != 0 && board[i] == board[i+1] && board[i] == board[i+2]) {
                return true;
            }
        }
        
        // Check columns
        for (int i = 0; i < 3; i++) {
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
    
    // Place a mark at the specified position (0-8)
    void place_mark(int position, int player) {
        if (position >= 0 && position < 9) {
            board[position] = player;
        }
    }
    
    // Check if a position is empty
    bool is_empty(int position) const {
        return board[position] == 0;
    }
    
    // Get the current state of a position
    int get_position(int position) const {
        return board[position];
    }
};