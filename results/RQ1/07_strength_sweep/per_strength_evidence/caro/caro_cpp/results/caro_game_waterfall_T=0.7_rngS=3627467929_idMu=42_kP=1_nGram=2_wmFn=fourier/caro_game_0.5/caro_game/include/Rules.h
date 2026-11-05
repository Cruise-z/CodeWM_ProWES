#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Check if there is a winner on the board
    // Returns true if there is a winning condition, false otherwise
    bool check_win(const std::vector<int>& board) const;
};

#endif // RULES_H