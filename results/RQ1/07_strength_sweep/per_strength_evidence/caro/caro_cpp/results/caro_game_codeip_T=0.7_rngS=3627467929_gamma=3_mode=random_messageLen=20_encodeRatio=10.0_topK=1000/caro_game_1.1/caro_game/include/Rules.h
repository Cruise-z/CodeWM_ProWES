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
     * Check if there is a winner in the current board state
     * @param board The current board state represented as a vector of integers
     *              where 0 represents empty, 1 represents player1, and 2 represents player2
     * @return true if there's a winner, false otherwise
     */
    virtual bool check_win(const std::vector<int>& board) const = 0;
    
    /**
     * Check if the game is a draw (board is full and no winner)
     * @param board The current board state
     * @return true if the game is a draw, false otherwise
     */
    virtual bool check_draw(const std::vector<int>& board) const = 0;
};

#endif // RULES_H