#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    /**
     * Check if there is a winner on the board
     * @param board A 3x3 grid represented as vector of vectors
     *              where 0 = empty, 1 = X, 2 = O
     * @return 0 if no winner, 1 if X wins, 2 if O wins
     */
    int check_win(const std::vector<std::vector<int>>& board) const;
};

#endif // RULES_H