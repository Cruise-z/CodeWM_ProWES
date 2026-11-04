#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    /**
     * Check if there is a winner on the board
     * @param board A 3x3 grid representing the current state of the game
     * @return True if there is a winner, false otherwise
     */
    bool check_win(const std::vector<std::vector<int>>& board) const;
};

#endif // RULES_H