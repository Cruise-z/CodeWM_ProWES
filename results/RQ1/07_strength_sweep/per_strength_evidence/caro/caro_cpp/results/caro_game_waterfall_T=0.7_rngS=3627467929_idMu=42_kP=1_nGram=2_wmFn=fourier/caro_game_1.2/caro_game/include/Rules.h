#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    bool check_win(const std::vector<int>& board) const;
};

#endif // RULES_H