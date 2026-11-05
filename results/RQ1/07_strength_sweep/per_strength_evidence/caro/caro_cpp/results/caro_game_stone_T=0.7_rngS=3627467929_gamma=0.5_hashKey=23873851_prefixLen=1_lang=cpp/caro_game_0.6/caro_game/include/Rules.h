#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Rules enforces the Tic-Tac-Toe game rules
 * 
 * This class handles win condition checking and other game rules.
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
     * @brief Check if there is a winner
     * 
     * @return true if there is a winning condition
     * @return false if there is no winner yet
     */
    bool check_win();
};

#endif // TICTACTOE_RULES_H