#ifndef RULES_H
#define RULES_H

#include <array>

class Rules {
public:
    Rules();
    ~Rules();
    
    /**
     * Checks if there is a winner on the board
     * @param board The current state of the board (array of 9 integers)
     * @return true if there is a winner, false otherwise
     */
    bool check_win(const std::array<int, 9>& board) const;
    
    /**
     * Checks if the game is a draw (board full with no winner)
     * @param board The current state of the board (array of 9 integers)
     * @return true if the game is a draw, false otherwise
     */
    bool is_draw(const std::array<int, 9>& board) const;

private:
    /**
     * Helper method to check if a specific player has won
     * @param board The current state of the board (array of 9 integers)
     * @param player The player ID to check for win (1 or 2)
     * @return true if the specified player has won, false otherwise
     */
    bool check_winner(const std::array<int, 9>& board, int player) const;
};

#endif // RULES_H