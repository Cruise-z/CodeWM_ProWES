#include "Rules.h"

// Concrete implementation of Rules for Tic Tac Toe
class TicTacToeRules : public Rules {
private:
    // Store the game board state (0-8 for a 3x3 board)
    // true means X, false means O (or empty if not set)
    bool board_[9] = {false}; // Initialize all positions as empty
    bool is_x_turn_ = true; // X goes first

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
    bool check_win() override {
        // Check rows
        for (int i = 0; i < 9; i += 3) {
            if (board_[i] && board_[i+1] && board_[i+2]) {
                return true;
            }
        }
        
        // Check columns
        for (int i = 0; i < 3; ++i) {
            if (board_[i] && board_[i+3] && board_[i+6]) {
                return true;
            }
        }
        
        // Check diagonals
        if (board_[0] && board_[4] && board_[8]) {
            return true;
        }
        if (board_[2] && board_[4] && board_[6]) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Set a mark on the board at the specified position
     * @param position The position where the mark should be placed (0-8 for a 3x3 board)
     * @param is_x Whether the mark is an X (true) or O (false)
     */
    void set_mark(int position, bool is_x) {
        if (position >= 0 && position < 9) {
            board_[position] = is_x;
        }
    }
    
    /**
     * Get the current turn (X's turn or O's turn)
     * @return true if it's X's turn, false if it's O's turn
     */
    bool get_is_x_turn() const {
        return is_x_turn_;
    }
    
    /**
     * Switch turns between X and O
     */
    void switch_turn() {
        is_x_turn_ = !is_x_turn_;
    }
};