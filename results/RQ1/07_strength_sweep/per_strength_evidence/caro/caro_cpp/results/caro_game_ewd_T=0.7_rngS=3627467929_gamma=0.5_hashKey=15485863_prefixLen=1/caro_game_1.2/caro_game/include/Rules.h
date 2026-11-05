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
     * Check if there is a winner in the current game state
     * @param board The current state of the board represented as a vector of integers
     *              where 0 represents an empty cell, 1 represents player 1's mark, and 2 represents player 2's mark
     * @return true if there is a winner, false otherwise
     */
    virtual bool check_win(const std::vector<int>& board) const = 0;
};

#endif // RULES_H