#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Implements the rules and win conditions for Tic-Tac-Toe
 * 
 * The Rules class manages all game logic related to determining
 * win conditions, draw states, and valid moves within the game.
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
     * @brief Check if the game has ended in a draw
     * 
     * Evaluates the current board state to determine if all positions
     * are filled and no player has won.
     * 
     * @return true if the game is a draw
     * @return false if the game is not yet concluded
     */
    bool check_draw() const;

    /**
     * @brief Validate if a move at the specified position is legal
     * 
     * Checks if placing a mark at the given position is valid according
     * to the current game state.
     * 
     * @param position The position (0-8) to validate
     * @return true if the move is valid
     * @return false if the position is invalid or already occupied
     */
    bool is_valid_move(int position) const;

    /**
     * @brief Get the current board state
     * 
     * Returns the internal representation of the board state.
     * 
     * @return A constant reference to the board state array
     */
    const int* get_board_state() const;

    /**
     * @brief Set a mark at the specified position
     * 
     * Places a player's mark (1 for player1, -1 for player2) at the given position.
     * 
     * @param position The position (0-8) where the mark should be placed
     * @param player_id The ID of the player (1 or -1) placing the mark
     * @return true if the mark was successfully placed
     * @return false if the position is invalid or already occupied
     */
    bool set_mark(int position, int player_id);

private:
    static const int BOARD_SIZE = 9; ///< Size of the Tic-Tac-Toe board (3x3)
    int board_[BOARD_SIZE]; ///< Internal representation of the game board
    
    // Prevent copying to avoid state management issues
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
};

#endif // TICTACTOE_RULES_H