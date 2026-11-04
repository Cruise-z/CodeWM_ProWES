#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
private:
    std::vector<int> board;

public:
    Rules();
    ~Rules();
    
    bool check_win();
    void update_board(const std::vector<int>& new_board);
};

#endif // RULES_H