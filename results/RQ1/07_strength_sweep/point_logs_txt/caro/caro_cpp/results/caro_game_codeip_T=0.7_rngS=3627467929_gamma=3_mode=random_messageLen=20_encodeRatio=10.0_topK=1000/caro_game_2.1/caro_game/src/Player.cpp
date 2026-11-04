#include "Player.h"

// Concrete implementation of Player for Tic Tac Toe
class TicTacToePlayer : public Player {
private:
    // Store the player's marks on the board
    // Using a simple array to track positions (0-8 for a 3x3 board)
    bool marks_[9] = {false}; // false means empty, true means marked
    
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
            marks_[position] = true;
        }
    }
};