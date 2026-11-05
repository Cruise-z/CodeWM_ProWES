#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    virtual ~Rules() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    /**
     * Check if there is a winner on the board
     * @param board The current state of the board represented as a vector of integers
     *              where 0 = empty, 1 = player1 mark, 2 = player2 mark
     * @return true if there is a winner, false otherwise
     */
    virtual bool check_win(const std::vector<int>& board) const = 0;
    
    /**
     * Check if the game is a draw
     * @param board The current state of the board
     * @return true if the game is a draw, false otherwise
     */
    virtual bool check_draw(const std::vector<int>& board) const = 0;
};

#endif // RULES_H