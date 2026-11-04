#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Manages the rules and win conditions for the Tic-Tac-Toe game
 * 
 * The Rules class encapsulates all game logic related to determining
 * win conditions, draw states, and other rule enforcement.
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
     * Evaluates the current board state to determine if a player has won.
     * 
     * @return true if there is a winning condition, false otherwise
     */
    bool check_win() const;

    /**
     * @brief Check if the game is a draw
     * 
     * Evaluates the current board state to determine if the game has ended in a draw.
     * 
     * @return true if the game is a draw, false otherwise
     */
    bool is_draw() const;

    /**
     * @brief Set the board state for rule evaluation
     * 
     * Allows the game to update the internal board representation for rule checking.
     * 
     * @param board_state An array representing the current board state (0-8)
     */
    void set_board_state(const int board_state[9]);

private:
    int board_[9]; ///< Internal representation of the game board (0-8)

    // Prevent copying to avoid state management issues
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
};

#endif // TICTACTOE_RULES_H