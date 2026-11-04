#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

#include <vector>

class Rules {
public:
    Rules();
    ~Rules();

    bool check_win(const std::vector<int>& marks) const;

private:
    static const std::vector<std::vector<int>> WINNING_COMBINATIONS;
};

#endif // TICTACTOE_RULES_H