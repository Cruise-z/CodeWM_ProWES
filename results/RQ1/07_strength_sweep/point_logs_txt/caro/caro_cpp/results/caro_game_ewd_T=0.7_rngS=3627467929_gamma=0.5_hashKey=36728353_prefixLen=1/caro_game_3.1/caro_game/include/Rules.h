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
     * @brief Check if the current board state results in a win
     * 
     * Evaluates the current game board to determine if there is a winning
     * combination of marks (three in a row, column, or diagonal).
     * 
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const;

    /**
     * @brief Check if the game has ended in a draw
     * 
     * Determines whether all positions on the board are filled
     * and no player has won, indicating a draw.
     * 
     * @return true if the game is a draw, false otherwise
     */
    bool check_draw() const;

    /**
     * @brief Get the current player's turn
     * 
     * Returns which player's turn it currently is (typically 1 or 2).
     * 
     * @return int representing the current player number (1 or 2)
     */
    int get_current_player() const;

    /**
     * @brief Set the current player's turn
     * 
     * Updates which player's turn it currently is.
     * 
     * @param player_number The player number (1 or 2) whose turn it now is
     */
    void set_current_player(int player_number);

    /**
     * @brief Mark a position on the board with a player's mark
     * 
     * Places a mark (typically X or O) at the specified position on the board.
     * 
     * @param position The position (0-8) where the mark should be placed
     * @param player_number The player number (1 or 2) placing the mark
     */
    void place_mark(int position, int player_number);

    /**
     * @brief Check if a position is valid (empty and within bounds)
     * 
     * Validates whether a given position is available for marking.
     * 
     * @param position The position (0-8) to validate
     * @return true if the position is valid, false otherwise
     */
    bool is_valid_position(int position) const;

private:
    // 3x3 game board represented as an array of 9 elements
    // Each element can be 0 (empty), 1 (player 1), or 2 (player 2)
    int board_[9];
    
    // Current player (1 or 2)
    int current_player_;

    // Prevent copying to avoid resource management issues
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
};

#endif // TICTACTOE_RULES_H