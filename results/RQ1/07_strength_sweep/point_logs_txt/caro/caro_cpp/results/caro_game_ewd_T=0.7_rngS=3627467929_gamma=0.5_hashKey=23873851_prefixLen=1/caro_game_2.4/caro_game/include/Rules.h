#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Check if there's a winner on the board
    // Returns true if there's a winning condition, false otherwise
    bool check_win(const std::vector<int>& board) const;
};

#endif // RULES_H