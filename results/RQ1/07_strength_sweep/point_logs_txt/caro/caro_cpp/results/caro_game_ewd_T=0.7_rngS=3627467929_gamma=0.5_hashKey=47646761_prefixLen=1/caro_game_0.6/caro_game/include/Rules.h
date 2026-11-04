#ifndef RULES_H
#define RULES_H

#include <vector>
#include <array>

class Rules {
private:
    // 3x3 board represented as a vector of vectors
    std::vector<std::vector<char>> board;
    
    // Initialize the board with empty spaces
    void initialize_board();

public:
    Rules();
    ~Rules() = default;
    
    // Check if there's a winner
    bool check_win() const;
    
    // Check if the game ended in a draw
    bool check_draw() const;
    
    // Make a move at the specified position for the given player
    // Returns true if successful, false otherwise
    bool make_move(int position, char player);
    
    // Get the current state of the board
    const std::vector<std::vector<char>>& get_board() const;
    
    // Reset the board to initial state
    void reset_board();
};

#endif // RULES_H