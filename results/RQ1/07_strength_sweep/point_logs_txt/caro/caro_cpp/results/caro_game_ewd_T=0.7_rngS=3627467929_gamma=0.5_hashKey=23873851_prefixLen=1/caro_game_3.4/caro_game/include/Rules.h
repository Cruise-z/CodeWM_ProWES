#ifndef RULES_H
#define RULES_H

#include <array>
#include <vector>

class Rules {
public:
    Rules();
    ~Rules();
    
    /**
     * Checks if there is a winner on the board
     * @param board The current state of the board (array of 9 elements)
     * @return true if there is a winner, false otherwise
     */
    bool check_win(const std::array<int, 9>& board) const;
    
    /**
     * Checks if the game is a draw (board full with no winner)
     * @param board The current state of the board (array of 9 elements)
     * @return true if the game is a draw, false otherwise
     */
    bool check_draw(const std::array<int, 9>& board) const;
    
    /**
     * Gets the winning player (1 or 2) if there is a winner
     * @param board The current state of the board (array of 9 elements)
     * @return 0 if no winner, 1 if player 1 wins, 2 if player 2 wins
     */
    int get_winner(const std::array<int, 9>& board) const;

private:
    /**
     * Defines all possible winning combinations
     * Each combination is a vector of three positions that form a line
     */
    static const std::vector<std::vector<int>> WINNING_COMBINATIONS;
};

#endif // RULES_H