#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    Rules();
    ~Rules();
    
    /**
     * Checks if there is a winner on the board
     * @param board The current state of the board represented as a vector of integers
     * @return true if there is a winner, false otherwise
     */
    bool check_win(const std::vector<int>& board) const;
    
    /**
     * Checks if the game is a draw (board is full and no winner)
     * @param board The current state of the board represented as a vector of integers
     * @return true if the game is a draw, false otherwise
     */
    bool check_draw(const std::vector<int>& board) const;
};

#endif // RULES_H