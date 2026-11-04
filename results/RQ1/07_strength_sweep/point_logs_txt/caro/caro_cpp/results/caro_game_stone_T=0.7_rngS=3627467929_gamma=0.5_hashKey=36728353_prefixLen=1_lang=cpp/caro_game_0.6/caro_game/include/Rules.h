#ifndef RULES_H
#define RULES_H

#include <vector>
#include <set>

class Rules {
public:
    // Check if there is a winner based on current board state
    bool check_win(const std::vector<int>& board_state) const;
    
    // Check if the game is a draw (board is full with no winner)
    bool is_draw(const std::vector<int>& board_state) const;
    
    // Check if a move is valid (position is within bounds and not occupied)
    bool is_valid_move(int position, const std::vector<int>& board_state) const;

private:
    // Define winning combinations (rows, columns, diagonals)
    static const std::vector<std::vector<int>> WINNING_COMBINATIONS;
};

#endif // RULES_H