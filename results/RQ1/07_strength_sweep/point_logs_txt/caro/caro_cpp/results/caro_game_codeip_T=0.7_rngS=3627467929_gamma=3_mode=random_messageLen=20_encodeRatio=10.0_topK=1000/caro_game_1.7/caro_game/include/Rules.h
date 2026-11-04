#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    /**
     * Checks if there is a winner on the board.
     * @param board A 3x3 grid represented as a vector of vectors,
     *              where 0 means empty, 1 means X, 2 means O.
     * @return 1 if X wins, 2 if O wins, 0 if no winner.
     */
    int check_win(const std::vector<std::vector<int>>& board) const;
};

#endif // RULES_H