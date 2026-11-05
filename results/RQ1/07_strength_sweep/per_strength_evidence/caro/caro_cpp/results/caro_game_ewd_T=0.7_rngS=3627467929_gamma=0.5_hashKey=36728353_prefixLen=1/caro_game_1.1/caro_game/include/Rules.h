#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Rules encapsulates the game rules for Tic-Tac-Toe
 * 
 * This class provides methods to check game state conditions such as winning
 * and drawing scenarios according to standard Tic-Tac-Toe rules.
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
     * @return true if there is a winning condition, false otherwise
     */
    bool check_win();

private:
    // Disable copy constructor and assignment operator
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
};

#endif // TICTACTOE_RULES_H