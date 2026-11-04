#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Rules manages the game rules for Tic-Tac-Toe
 * 
 * This class implements the core game logic including win detection
 * and other rule enforcement mechanisms.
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
     * @brief Check if there is a winner in the current game state
     * 
     * @return true if there is a winner
     * @return false if there is no winner yet
     */
    bool check_win();
};

#endif // TICTACTOE_RULES_H