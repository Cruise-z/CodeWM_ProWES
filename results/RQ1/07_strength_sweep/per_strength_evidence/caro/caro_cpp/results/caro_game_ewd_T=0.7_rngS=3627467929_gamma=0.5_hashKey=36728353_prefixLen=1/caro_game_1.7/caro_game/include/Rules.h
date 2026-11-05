#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Rules encapsulates the logic for determining game outcomes in Tic-Tac-Toe
 * 
 * This class implements the core game rules including checking for wins,
 * draws, and validating moves. It maintains the game state internally
 * and provides methods to query the current status.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     * 
     * Initializes the rules engine with an empty game board
     */
    Rules();

    /**
     * @brief Destroy the Rules object
     */
    ~Rules();

    /**
     * @brief Check if there is a winner in the current game state
     * 
     * Evaluates the current board state to determine if any player has won
     * 
     * @return true if there is a winner
     * @return false if there is no winner yet
     */
    bool check_win() const;

    /**
     * @brief Check if the game is a draw
     * 
     * Determines if all positions are filled and no player has won
     * 
     * @return true if the game is a draw
     * @return false if the game is not a draw
     */
    bool check_draw() const;

    /**
     * @brief Validate if a move is legal
     * 
     * Checks if placing a mark at the specified position is valid
     * 
     * @param position The position (0-8) to validate
     * @return true if the move is valid
     * @return false if the move is invalid
     */
    bool is_valid_move(int position) const;

    /**
     * @brief Get the current board state
     * 
     * Returns the internal representation of the board
     * 
     * @return A constant reference to the board state
     */
    const int* get_board() const;

    /**
     * @brief Place a mark on the board
     * 
     * Updates the board with a player's mark at the specified position
     * 
     * @param position The position (0-8) where the mark should be placed
     * @param player The player identifier (1 or 2)
     * @return true if the mark was successfully placed
     * @return false if the position is invalid or already occupied
     */
    bool place_mark(int position, int player);

private:
    static const int BOARD_SIZE = 9;  ///< Size of the Tic-Tac-Toe board
    int board_[BOARD_SIZE];           ///< Internal representation of the game board
};

#endif // TICTACTOE_RULES_H