#include "Player.h"

// Concrete implementation of Player for Tic Tac Toe
class TicTacToePlayer : public Player {
private:
    // Store the player's marks (X or O)
    char mark;
    
public:
    // Constructor to set the player's mark
    explicit TicTacToePlayer(char player_mark) : mark(player_mark) {}
    
    // Destructor
    ~TicTacToePlayer() override = default;
    
    // Place a mark at the specified position
    void place_mark(int position) override {
        // In a real implementation, this would place the mark on the board
        // For this exercise, we'll just print a message
        // In a full implementation, we might store the position or update a board state
    }
};