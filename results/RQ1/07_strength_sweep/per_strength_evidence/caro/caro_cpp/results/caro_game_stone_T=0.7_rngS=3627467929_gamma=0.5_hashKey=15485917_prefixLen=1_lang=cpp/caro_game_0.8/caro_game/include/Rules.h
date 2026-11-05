#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules();
    ~Rules();
    
    bool check_win(const std::vector<int>& board, int player_id) const;
};

#endif // RULES_H