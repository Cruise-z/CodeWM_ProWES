#ifndef RULES_H
#define RULES_H

#include <vector>
#include <cstdint>

class Rules {
public:
    Rules() = default;
    virtual ~Rules() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    /**
     * Check if there is a winner on the board
     * @param board The current game board state
     * @param player The player symbol to check for winning condition
     * @return true if the player has won, false otherwise
     */
    virtual bool check_win(const std::vector<std::vector<char>>& board, char player) const;
};

#endif // RULES_H