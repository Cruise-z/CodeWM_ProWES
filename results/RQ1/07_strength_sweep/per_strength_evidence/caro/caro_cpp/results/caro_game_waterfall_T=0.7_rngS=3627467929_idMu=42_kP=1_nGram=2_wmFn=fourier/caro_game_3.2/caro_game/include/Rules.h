#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    /**
     * Check if there is a winner on the board
     * @param board The current board state represented as a vector of integers
     * @return True if there is a winner, false otherwise
     */
    bool check_win(const std::vector<int>& board) const;
};

#endif // RULES_H