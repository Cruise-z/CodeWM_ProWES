#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Check if there is a winner on the board
    // Returns true if there's a winner, false otherwise
    bool check_win(const std::vector<std::vector<int>>& board) const;
    
    // Check if the game is a draw (board full with no winner)
    // Returns true if the game is a draw, false otherwise
    bool check_draw(const std::vector<std::vector<int>>& board) const;
    
    // Check if a position is valid (within board boundaries and empty)
    // Returns true if the position is valid, false otherwise
    bool is_valid_position(int row, int col, const std::vector<std::vector<int>>& board) const;
};

#endif // RULES_H