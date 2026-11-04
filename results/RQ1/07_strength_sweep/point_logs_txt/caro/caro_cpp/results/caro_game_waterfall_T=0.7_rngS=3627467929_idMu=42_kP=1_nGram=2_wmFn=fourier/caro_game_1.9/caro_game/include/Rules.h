#ifndef RULES_H
#define RULES_H

#include "Player.h"
#include <vector>

class Rules {
public:
    // Check if there is a winner based on the marks of two players
    bool check_win(const std::vector<int>& player1_marks, const std::vector<int>& player2_marks) const;
    
    // Check if the game is a draw (board is full with no winner)
    bool check_draw(const std::vector<int>& player1_marks, const std::vector<int>& player2_marks) const;
};

#endif // RULES_H