#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    /**
     * Checks if there is a winner on the board.
     * @param board A 3x3 grid representing the current state of the game.
     *              Each cell contains 0 (empty), 1 (X), or 2 (O).
     * @return 0 if no winner, 1 if X wins, 2 if O wins.
     */
    int check_win(const std::vector<std::vector<int>>& board) const;
};

#endif // RULES_H