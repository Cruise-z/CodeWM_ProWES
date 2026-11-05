#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    bool check_win(const std::vector<int>& player_marks, const std::vector<int>& opponent_marks) const;
};

#endif // RULES_H