#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules();
    ~Rules();
    
    /**
     * Check if there is a winner in the current board state
     * @param board The current board state represented as a vector of integers
     *              where 0 = empty, 1 = player1 mark, 2 = player2 mark
     * @return true if there's a winner, false otherwise
     */
    bool check_win(const std::vector<int>& board) const;
    
    /**
     * Check if the game is a draw (board is full and no winner)
     * @param board The current board state
     * @return true if the game is a draw, false otherwise
     */
    bool check_draw(const std::vector<int>& board) const;

private:
    /**
     * Helper method to check if a specific player has won
     * @param board The current board state
     * @param player The player to check for (1 or 2)
     * @return true if the specified player has won, false otherwise
     */
    bool check_winner(const std::vector<int>& board, int player) const;
};

#endif // RULES_H