#include "Rules.h"

// Implementation of the Rules class
// Since this is a pure virtual interface, we need to provide a concrete implementation
// For a basic tic-tac-toe game, we'll implement a simple win checking mechanism

class ConcreteRules : public Rules {
private:
    // Simple board representation (3x3 grid)
    // 0 = empty, 1 = player1, 2 = player2
    int board[3][3] = {{0, 0, 0}, {0, 0, 0}, {0, 0, 0}};
    
public:
    ConcreteRules() = default;
    ~ConcreteRules() override = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    ConcreteRules(const ConcreteRules&) = delete;
    ConcreteRules& operator=(const ConcreteRules&) = delete;
    
    /**
     * Check if there is a winner in the current game state
     * @return true if there is a winner, false otherwise
     */
    bool check_win() override {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] != 0 && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
                return true;
            }
        }
        
        // Check diagonals
        if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return true;
        }
        if (board[0][2] != 0 && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Set a mark on the board at the specified position
     * @param position The position where the mark should be placed (0-8 for a 3x3 board)
     * @param player The player who places the mark (1 or 2)
     */
    void set_mark(int position, int player) {
        if (position >= 0 && position < 9) {
            int row = position / 3;
            int col = position % 3;
            board[row][col] = player;
        }
    }
    
    /**
     * Get the current board state
     * @return The current board state
     */
    const int (&get_board()[3][3]) {
        return board;
    }
};