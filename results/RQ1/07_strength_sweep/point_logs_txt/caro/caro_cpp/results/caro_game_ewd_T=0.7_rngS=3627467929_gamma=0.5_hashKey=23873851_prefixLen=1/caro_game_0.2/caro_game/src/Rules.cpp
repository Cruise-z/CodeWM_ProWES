#include "Rules.h"
#include <vector>
#include <algorithm>

// Concrete implementation of the Rules class
class ConcreteRules : public Rules {
private:
    // Board state to track marks
    // Using a vector of booleans to represent whether a position is marked
    static constexpr int BOARD_SIZE = 9;
    std::vector<bool> board_state;

public:
    ConcreteRules() : board_state(BOARD_SIZE, false) {}
    ~ConcreteRules() override = default;
    
    // Check if there is a winner in the current game state
    bool check_win() const override {
        // Check rows
        for (int i = 0; i < 3; ++i) {
            if (board_state[i * 3] && 
                board_state[i * 3 + 1] && 
                board_state[i * 3 + 2]) {
                return true;
            }
        }
        
        // Check columns
        for (int i = 0; i < 3; ++i) {
            if (board_state[i] && 
                board_state[i + 3] && 
                board_state[i + 6]) {
                return true;
            }
        }
        
        // Check diagonals
        if (board_state[0] && board_state[4] && board_state[8]) {
            return true;
        }
        
        if (board_state[2] && board_state[4] && board_state[6]) {
            return true;
        }
        
        return false;
    }
    
    // Update the board state when a mark is placed
    void update_board(int position, bool mark) {
        if (position >= 0 && position < BOARD_SIZE) {
            board_state[position] = mark;
        }
    }
    
    // Get the current board state
    const std::vector<bool>& get_board_state() const {
        return board_state;
    }
};