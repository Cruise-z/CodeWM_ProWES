#include "Rules.h"

// Concrete implementation of Rules for Tic Tac Toe
class TicTacToeRules : public Rules {
private:
    // Store the game board state
    // 0 = empty, 1 = X, 2 = O
    int board[9] = {0};

public:
    TicTacToeRules() = default;
    ~TicTacToeRules() override = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    TicTacToeRules(const TicTacToeRules&) = delete;
    TicTacToeRules& operator=(const TicTacToeRules&) = delete;
    
    /**
     * Check if there is a winner in the current game state
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const override {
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
    
    /**
     * Set the board state for testing purposes
     * @param state An array representing the 3x3 board (0-8)
     */
    void set_board_state(const int state[9]) {
        for (int i = 0; i < 9; i++) {
            board[i] = state[i];
        }
    }
    
    /**
     * Get the current board state
     * @return A reference to the internal board array
     */
    const int* get_board_state() const {
        return board;
    }
};