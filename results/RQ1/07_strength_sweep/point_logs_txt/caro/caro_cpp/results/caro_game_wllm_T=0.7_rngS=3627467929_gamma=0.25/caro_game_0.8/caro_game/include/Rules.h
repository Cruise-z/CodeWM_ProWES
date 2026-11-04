#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Check if there's a winner on the board
    // Returns true if a player has won, false otherwise
    bool check_win(const std::vector<int>& board) const;
    
    // Check if the game is a draw (board full with no winner)
    // Returns true if the game is a draw, false otherwise
    bool check_draw(const std::vector<int>& board) const;
    
    // Check if a move is valid (position is within bounds and cell is empty)
    // Returns true if the move is valid, false otherwise
    bool is_valid_move(int position, const std::vector<int>& board) const;
};

#endif // TICTACTOE_RULES_H