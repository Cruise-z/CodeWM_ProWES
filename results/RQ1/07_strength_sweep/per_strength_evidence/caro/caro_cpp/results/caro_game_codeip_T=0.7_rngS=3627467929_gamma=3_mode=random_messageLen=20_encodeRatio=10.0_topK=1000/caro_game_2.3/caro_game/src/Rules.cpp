#include "Rules.h"

// Concrete implementation of Rules for Tic Tac Toe
// This implementation tracks the game state and checks win/draw conditions

class TicTacToeRules : public Rules {
private:
    // 3x3 board represented as a 1D array of 9 elements
    // Each element can be 0 (empty), 1 (player1), or 2 (player2)
    int board_[9] = {0};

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
     * Check if the game is a draw
     * @return true if the game is a draw, false otherwise
     */
    bool check_draw() const override {
        // Check if all positions are filled
        for (int i = 0; i < 9; ++i) {
            if (board_[i] == 0) {
                return false;
            }
        }
        // If no empty positions and no winner, it's a draw
        return !check_win();
    }
    
    /**
     * Check if a move is valid
     * @param position The position to check
     * @return true if the move is valid, false otherwise
     */
    bool is_valid_move(int position) const override {
        // Position must be between 0 and 8 inclusive
        if (position < 0 || position > 8) {
            return false;
        }
        // Position must be empty
        return board_[position] == 0;
    }
    
    /**
     * Make a move on the board
     * @param position The position to place the mark (0-8)
     * @param player The player making the move (1 or 2)
     * @return true if the move was successful, false otherwise
     */
    bool make_move(int position, int player) {
        if (!is_valid_move(position)) {
            return false;
        }
        board_[position] = player;
        return true;
    }
    
    /**
     * Get the current state of a position on the board
     * @param position The position to query (0-8)
     * @return 0 (empty), 1 (player1), or 2 (player2)
     */
    int get_position_state(int position) const {
        if (position < 0 || position > 8) {
            return 0; // Invalid position returns empty
        }
        return board_[position];
    }
    
    /**
     * Reset the game board
     */
    void reset_board() {
        for (int i = 0; i < 9; ++i) {
            board_[i] = 0;
        }
    }
};