#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Rules encapsulates the game logic for Tic-Tac-Toe
 * 
 * This class implements the core rules of the Tic-Tac-Toe game,
 * including checking for winning conditions and managing the game state.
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
     * This method evaluates the current board state to determine
     * if any player has won the game according to standard Tic-Tac-Toe rules.
     * 
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const;
};

#endif // TICTACTOE_RULES_H