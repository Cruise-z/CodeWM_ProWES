#ifndef RULES_H
#define RULES_H

#include <vector>
#include <cstdint>

class Rules {
public:
    Rules();
    ~Rules();
    
    // Check if there's a winner on the board
    // Returns true if there's a win, false otherwise
    bool check_win(const std::vector<int8_t>& board) const;
    
    // Check if the game is a draw (board full with no winner)
    // Returns true if it's a draw, false otherwise
    bool check_draw(const std::vector<int8_t>& board) const;
    
    // Check if a move is valid (position is within bounds and cell is empty)
    // Returns true if the move is valid, false otherwise
    bool is_valid_move(const std::vector<int8_t>& board, int position) const;

private:
    static constexpr int BOARD_SIZE = 9;
    static constexpr int WINNING_COMBINATIONS[8][3] = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8},  // rows
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8},  // columns
        {0, 4, 8}, {2, 4, 6}              // diagonals
    };
};

#endif // RULES_H