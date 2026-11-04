#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    bool check_win(const std::vector<int>& board, int player_id);
    bool is_board_full(const std::vector<int>& board);
    bool is_valid_move(const std::vector<int>& board, int position);
};

#endif // RULES_H