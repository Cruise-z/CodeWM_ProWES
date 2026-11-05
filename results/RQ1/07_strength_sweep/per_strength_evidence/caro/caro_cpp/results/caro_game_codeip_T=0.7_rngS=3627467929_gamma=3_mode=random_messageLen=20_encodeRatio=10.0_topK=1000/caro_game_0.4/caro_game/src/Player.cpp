#include "Player.h"

// Concrete implementation of Player for Tic Tac Toe
class TicTacToePlayer : public Player {
private:
    // Store the player's marks on the board
    // Using a simple array to represent the 3x3 board
    // 0 = empty, 1 = X, 2 = O
    int board[9] = {0};

public:
    TicTacToePlayer() = default;
    ~TicTacToePlayer() override = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    TicTacToePlayer(const TicTacToePlayer&) = delete;
    TicTacToePlayer& operator=(const TicTacToePlayer&) = delete;
    
    /**
     * Place a mark at the specified position
     * @param position The position where the mark should be placed (0-8 for a 3x3 board)
     */
    void place_mark(int position) override {
        if (position >= 0 && position < 9) {
            // For simplicity, we'll alternate between X (1) and O (2)
            // In a real implementation, this might be determined by the game state
            board[position] = 1; // Placeholder: always place X
        }
    }
};