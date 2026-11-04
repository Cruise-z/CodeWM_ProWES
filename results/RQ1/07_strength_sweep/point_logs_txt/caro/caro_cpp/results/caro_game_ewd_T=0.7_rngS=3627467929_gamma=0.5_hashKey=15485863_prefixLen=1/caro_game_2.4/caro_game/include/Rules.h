#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Implements the rules and win conditions for Tic-Tac-Toe
 * 
 * This class contains all the logic for determining game state,
 * including win detection and board validation.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Destroy the Rules object
     */
    ~Rules();

    /**
     * @brief Check if there is a winning condition on the board
     * 
     * @return true if there is a winner
     * @return false if there is no winner yet
     */
    bool check_win() const;
};

#endif // TICTACTOE_RULES_H