#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    bool check_win(const std::vector<int>& board) const;
    bool is_board_full(const std::vector<int>& board) const;
    bool is_valid_move(const std::vector<int>& board, int position) const;
};

#endif // TICTACTOE_RULES_H