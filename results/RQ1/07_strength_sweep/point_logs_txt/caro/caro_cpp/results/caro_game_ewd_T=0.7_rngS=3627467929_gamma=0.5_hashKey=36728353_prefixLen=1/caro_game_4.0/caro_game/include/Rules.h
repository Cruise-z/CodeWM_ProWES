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
     * @brief Check if the current board state results in a win
     * 
     * Evaluates the current game board to determine if there is a winner.
     * 
     * @return true if there is a winning condition
     * @return false otherwise
     */
    bool check_win() const;

    /**
     * @brief Validate if a move is legal
     * 
     * Checks whether placing a mark at the specified position is valid.
     * 
     * @param position The position (0-8) to validate
     * @return true if the move is valid
     * @return false otherwise
     */
    bool is_valid_move(int position) const;

    /**
     * @brief Get the current board state
     * 
     * Returns the internal representation of the game board.
     * 
     * @return An array representing the board state
     */
    const int* get_board() const;

    /**
     * @brief Place a mark on the board
     * 
     * Updates the board with a player's mark at the specified position.
     * 
     * @param position The position (0-8) where the mark should be placed
     * @param player The player identifier (1 or 2)
     */
    void place_mark(int position, int player);

private:
    static constexpr int BOARD_SIZE = 9; ///< Size of the Tic-Tac-Toe board
    int board_[BOARD_SIZE]; ///< Internal representation of the game board
    
    /**
     * @brief Initialize the board to empty state
     */
    void initialize_board();
    
    /**
     * @brief Check for winning combinations
     * 
     * Evaluates all possible winning lines on the board.
     * 
     * @return true if a winning combination exists
     * @return false otherwise
     */
    bool check_winning_combinations() const;
};

#endif // TICTACTOE_RULES_H