#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Manages the rules and win conditions for the Tic-Tac-Toe game
 * 
 * The Rules class encapsulates all game logic related to determining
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
     * @brief Check if the current board state results in a win
     * 
     * Evaluates the current game board to determine if there is a winner
     * based on standard Tic-Tac-Toe winning conditions (three in a row).
     * 
     * @return true if there is a winning condition
     * @return false otherwise
     */
    bool check_win() const;

    /**
     * @brief Check if the game has ended in a draw
     * 
     * Determines whether all positions on the board are filled
     * and no player has won, indicating a draw.
     * 
     * @return true if the game is a draw
     * @return false otherwise
     */
    bool check_draw() const;

    /**
     * @brief Validate if a move at the specified position is allowed
     * 
     * Checks whether placing a mark at the given position is valid
     * according to game rules (within bounds and not occupied).
     * 
     * @param position The position (0-8) to validate
     * @return true if the move is valid
     * @return false otherwise
     */
    bool is_valid_move(int position) const;

    /**
     * @brief Get the current board state
     * 
     * Returns the internal representation of the board state.
     * 
     * @return A constant reference to the board state
     */
    const int* get_board_state() const;

    /**
     * @brief Update the board with a player's move
     * 
     * Places a player's mark (1 for player1, -1 for player2) at the specified position.
     * 
     * @param position The position (0-8) where the mark should be placed
     * @param player_id The ID of the player making the move (1 or -1)
     * @return true if the move was successfully placed
     * @return false if the position is invalid or already occupied
     */
    bool make_move(int position, int player_id);

private:
    static const int BOARD_SIZE = 9; ///< Size of the Tic-Tac-Toe board (3x3)
    int board_[BOARD_SIZE]; ///< Internal representation of the game board
    
    // Prevent copying to avoid state management issues
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
};

#endif // TICTACTOE_RULES_H