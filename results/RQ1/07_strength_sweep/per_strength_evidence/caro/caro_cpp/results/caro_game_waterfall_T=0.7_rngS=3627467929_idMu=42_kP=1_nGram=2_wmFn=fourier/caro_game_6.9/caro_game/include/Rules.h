#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    /**
     * Check if the specified player has won the game
     * @param board The current game board represented as a vector of integers
     * @param player_id The ID of the player to check for a win (1 or 2)
     * @return True if the player has won, false otherwise
     */
    bool check_win(const std::vector<int>& board, int player_id) const;
    
    /**
     * Check if the game is a draw (board is full with no winner)
     * @param board The current game board represented as a vector of integers
     * @return True if the game is a draw, false otherwise
     */
    bool is_draw(const std::vector<int>& board) const;
};

#endif // RULES_H