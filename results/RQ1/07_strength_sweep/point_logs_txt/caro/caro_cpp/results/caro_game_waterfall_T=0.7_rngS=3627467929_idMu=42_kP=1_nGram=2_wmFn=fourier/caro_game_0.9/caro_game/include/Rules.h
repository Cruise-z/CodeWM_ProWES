#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Check if the specified player has won the game
    // Returns true if the player has won, false otherwise
    bool check_win(const std::vector<int>& board, int player_id) const;
    
    // Check if the game is a draw (board full with no winner)
    // Returns true if the game is a draw, false otherwise
    bool check_draw(const std::vector<int>& board) const;
};

#endif // RULES_H