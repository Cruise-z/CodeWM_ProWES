#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Implements the rules of the Tic-Tac-Toe game
 * 
 * This class encapsulates all game rules including win conditions,
 * draw conditions, and invalid move detection.
 */
class Rules {
public:
    /**
     * @brief Checks if there is a winner in the current game state
     * 
     * @return true if there is a winning condition, false otherwise
     */
    bool check_win() const;
};

#endif // TICTACTOE_RULES_H