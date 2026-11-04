#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Manages the rules and win conditions for Tic-Tac-Toe
 * 
 * This class encapsulates the core game rules including win detection
 * and board state validation for the Tic-Tac-Toe game.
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
     * @brief Check if there is a winner on the board
     * 
     * Evaluates the current board state to determine if a player has won
     * by getting three of their marks in a row (horizontally, vertically,
     * or diagonally).
     * 
     * @return true if there is a winner
     * @return false if there is no winner yet
     */
    bool check_win() const;

    /**
     * @brief Check if the game is a draw
     * 
     * Determines if all positions on the board are filled and there's no winner.
     * 
     * @return true if the game is a draw
     * @return false if the game is not a draw
     */
    bool check_draw() const;

    /**
     * @brief Validate if a move at the given position is valid
     * 
     * Checks if placing a mark at the specified position is allowed
     * (i.e., position is within bounds and not already occupied).
     * 
     * @param position The position (0-8) to validate
     * @return true if the position is valid for a move
     * @return false if the position is invalid
     */
    bool is_valid_move(int position) const;

private:
    // Board state storage (simplified for this implementation)
    // In a real implementation, this would track actual board positions
    static constexpr int BOARD_SIZE = 9;
    bool board_[BOARD_SIZE];  ///< Tracks occupied positions on the board

    // Disable copy constructor and assignment operator
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
};

#endif // TICTACTOE_RULES_H