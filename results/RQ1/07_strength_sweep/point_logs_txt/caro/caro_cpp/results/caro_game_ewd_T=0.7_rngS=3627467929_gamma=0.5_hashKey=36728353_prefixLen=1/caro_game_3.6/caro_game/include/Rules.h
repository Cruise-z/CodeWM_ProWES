#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Implements the rules and win conditions for Tic-Tac-Toe
 * 
 * The Rules class encapsulates all game logic related to determining
 * win conditions, draw states, and valid moves within the Tic-Tac-Toe game.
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
     * Evaluates the current board state to determine if any player has won.
     * 
     * @return true if there is a winning condition
     * @return false if no player has won yet
     */
    bool check_win() const;

    /**
     * @brief Check if the game ended in a draw
     * 
     * Evaluates if all positions on the board are filled with no winner.
     * 
     * @return true if the game is a draw
     * @return false if the game is not over yet
     */
    bool check_draw() const;

    /**
     * @brief Validate if a move at the specified position is legal
     * 
     * Checks if a given position is valid (within bounds and unoccupied).
     * 
     * @param position The position (0-8) to validate
     * @return true if the position is valid for a move
     * @return false if the position is invalid or already occupied
     */
    bool is_valid_move(int position) const;

    /**
     * @brief Get the current state of a specific position
     * 
     * Returns the player identifier (1 or 2) for a given position, or 0 if empty.
     * 
     * @param position The position (0-8) to query
     * @return int The player identifier (1, 2) or 0 if empty
     */
    int get_position_state(int position) const;

    /**
     * @brief Set the state of a specific position
     * 
     * Updates the board state at the specified position with the given player ID.
     * 
     * @param position The position (0-8) to update
     * @param player_id The player identifier (1 or 2) to set at the position
     */
    void set_position_state(int position, int player_id);

private:
    // 3x3 game board represented as an array of 9 elements
    // Each element holds 0 (empty), 1 (player 1), or 2 (player 2)
    int board_[9];

    // Prevent copying to avoid state management issues
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
};

#endif // TICTACTOE_RULES_H