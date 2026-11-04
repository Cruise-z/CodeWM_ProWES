#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules();
    ~Rules();
    
    bool check_win(const std::vector<int>& board);
    bool is_board_full(const std::vector<int>& board);
    int get_winner(const std::vector<int>& board);
};

#endif // RULES_H