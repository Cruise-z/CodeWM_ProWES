#ifndef RULES_H
#define RULES_H

#include <array>
#include <vector>

class Rules {
public:
    Rules();
    ~Rules();
    
    /**
     * Checks if the given player has won the game
     * @param board The current state of the board
     * @param player The player to check for win (1 or 2)
     * @return true if the player has won, false otherwise
     */
    bool check_win(const std::array<int, 9>& board, int player) const;
    
    /**
     * Checks if the game is a draw (board is full and no winner)
     * @param board The current state of the board
     * @return true if the game is a draw, false otherwise
     */
    bool check_draw(const std::array<int, 9>& board) const;
    
    /**
     * Validates if a move at the specified position is valid
     * @param board The current state of the board
     * @param position The position to validate (0-8)
     * @return true if the move is valid, false otherwise
     */
    bool is_valid_move(const std::array<int, 9>& board, int position) const;

private:
    /**
     * Helper method to check if a specific line (row, column, or diagonal) has a winning condition
     * @param board The current state of the board
     * @param line_indices Vector containing the indices of positions in the line
     * @param player The player to check for win
     * @return true if the player has won on this line, false otherwise
     */
    bool check_line(const std::array<int, 9>& board, const std::vector<int>& line_indices, int player) const;
};

#endif // RULES_H