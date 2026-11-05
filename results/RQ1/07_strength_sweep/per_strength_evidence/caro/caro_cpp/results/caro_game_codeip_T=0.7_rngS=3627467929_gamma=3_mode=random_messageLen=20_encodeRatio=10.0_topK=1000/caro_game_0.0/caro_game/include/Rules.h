#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Check if the specified player has won the game
    // Returns true if the player has won, false otherwise
    bool check_win(const std::vector<std::vector<int>>& board, int player_id) const;
};

#endif // RULES_H