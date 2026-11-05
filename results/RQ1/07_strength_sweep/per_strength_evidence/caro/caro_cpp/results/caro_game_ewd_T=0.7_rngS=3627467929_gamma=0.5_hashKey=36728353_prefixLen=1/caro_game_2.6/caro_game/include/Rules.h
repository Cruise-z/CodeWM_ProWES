#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Implements the rules and win conditions for Tic-Tac-Toe
 * 
 * The Rules class encapsulates all game logic related to determining
 * win conditions, validating moves, and managing the game state.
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
     * @brief Check if the game is a draw
     * 
     * Determines if the game has ended in a draw (board full with no winner).
     * 
     * @return true if the game is a draw
     * @return false if the game is not a draw
     */
    bool is_draw() const;

    /**
     * @brief Validate if a move at the specified position is legal
     * 
     * Checks if placing a mark at the given position is valid according to game rules.
     * 
     * @param position The position (0-8) to validate
     * @return true if the move is valid
     * @return false if the move is invalid
     */
    bool is_valid_move(int position) const;

    /**
     * @brief Get the current board state
     * 
     * Returns the current state of the game board represented as an array.
     * Each element represents a position on the board (0-8), with values:
     * - 0: empty position
     * - 1: player 1's mark ('X')
     * - 2: player 2's mark ('O')
     * 
     * @return const int* pointer to the board state array
     */
    const int* get_board_state() const;

    /**
     * @brief Place a mark at the specified position
     * 
     * Updates the board state by placing a mark at the given position.
     * Assumes the move is valid (checked via is_valid_move).
     * 
     * @param position The position (0-8) where the mark should be placed
     * @param player_id The ID of the player (1 or 2) placing the mark
     */
    void place_mark(int position, int player_id);

private:
    static const int BOARD_SIZE = 9;  ///< Size of the Tic-Tac-Toe board (3x3)
    int board_[BOARD_SIZE];           ///< Internal representation of the game board
};

#endif // TICTACTOE_RULES_H