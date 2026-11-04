#ifndef RULES_H
#define RULES_H

#include <array>

class Rules {
public:
    Rules();
    ~Rules();
    
    /**
     * Check if there is a winner on the board
     * @param board An array representing the current state of the board (0-8)
     * @return true if there is a winner, false otherwise
     */
    bool check_win(const std::array<int, 9>& board) const;
    
    /**
     * Check if the game is a draw
     * @param board An array representing the current state of the board (0-8)
     * @return true if the game is a draw, false otherwise
     */
    bool check_draw(const std::array<int, 9>& board) const;

private:
    /**
     * Helper method to check if a specific player has won
     * @param board An array representing the current state of the board (0-8)
     * @param player The player to check for win (1 or 2)
     * @return true if the specified player has won, false otherwise
     */
    bool check_winner(const std::array<int, 9>& board, int player) const;
};

#endif // RULES_H