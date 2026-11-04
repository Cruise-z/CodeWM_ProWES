#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Implements the rules and win conditions for Tic-Tac-Toe
 * 
 * The Rules class handles all game logic related to determining
 * win conditions, draw states, and validating moves.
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
     * @return true if there is a winner
     * @return false if there is no winner yet
     */
    bool check_win() const;

    /**
     * @brief Check if the game is a draw
     * 
     * Evaluates if all positions are filled and there is no winner.
     * 
     * @return true if the game is a draw
     * @return false if the game is not a draw
     */
    bool is_draw() const;

    /**
     * @brief Validate if a move is legal at the given position
     * 
     * Checks if a position is valid (between 0-8) and not already occupied.
     * 
     * @param position The position (0-8) to validate
     * @return true if the move is legal
     * @return false if the move is illegal
     */
    bool is_valid_move(int position) const;

    /**
     * @brief Get the current board state
     * 
     * Returns the current state of the game board represented as an array.
     * Each element represents a position (0-8) and contains either:
     * - 'X' for player 1's mark
     * - 'O' for player 2's mark  
     * - ' ' for empty position
     * 
     * @return const char* Pointer to the board state array
     */
    const char* get_board_state() const;

    /**
     * @brief Update the board with a player's mark
     * 
     * Places a mark ('X' or 'O') at the specified position on the board.
     * 
     * @param position The position (0-8) where to place the mark
     * @param mark The mark to place ('X' or 'O')
     * @return true if the mark was successfully placed
     * @return false if the position is invalid or already occupied
     */
    bool place_mark(int position, char mark);

private:
    static constexpr int BOARD_SIZE = 9;  ///< Size of the Tic-Tac-Toe board (3x3)
    char board_[BOARD_SIZE];              ///< Internal representation of the game board
};

#endif // TICTACTOE_RULES_H