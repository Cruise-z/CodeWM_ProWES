#include "Player.h"

// Concrete implementation of Player for Tic Tac Toe
// This is a simple implementation that does nothing when placing a mark
// In a real implementation, this would track the player's marks on the board

class TicTacToePlayer : public Player {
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
        // In a real implementation, this would place a mark on the board
        // For this exercise, we'll just validate the position
        if (position < 0 || position > 8) {
            // Handle invalid position - in practice, this might throw an exception
            return;
        }
        // Position is valid, mark would be placed here in a full implementation
    }
};