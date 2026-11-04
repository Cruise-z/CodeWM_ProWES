#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    // Constructor
    Rules();

    // Destructor
    ~Rules();

    // Check if the specified player has won the game
    bool check_win(const std::vector<int>& board, int player_id) const;

    // Check if the game is a draw (board is full and no winner)
    bool check_draw(const std::vector<int>& board) const;

    // Check if a move is valid (position is within bounds and cell is empty)
    bool is_valid_move(const std::vector<int>& board, int position) const;

private:
    // Helper function to check if a line (row, column, or diagonal) has winning pattern
    bool check_line(const std::vector<int>& board, int pos1, int pos2, int pos3, int player_id) const;
};

#endif // RULES_H