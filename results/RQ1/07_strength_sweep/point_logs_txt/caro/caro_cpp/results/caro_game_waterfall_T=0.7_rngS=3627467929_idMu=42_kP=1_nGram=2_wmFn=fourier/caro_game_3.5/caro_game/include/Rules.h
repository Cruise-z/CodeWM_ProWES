#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Check if there is a winner on the board
    // Returns true if there is a winner, false otherwise
    bool check_win(const std::vector<int>& board) const;
    
    // Check if the game is a draw (board is full and no winner)
    // Returns true if the game is a draw, false otherwise
    bool check_draw(const std::vector<int>& board) const;
    
    // Check if a position on the board is valid (empty and within bounds)
    // Returns true if the position is valid, false otherwise
    bool is_valid_position(int position) const;
};

#endif // RULES_H