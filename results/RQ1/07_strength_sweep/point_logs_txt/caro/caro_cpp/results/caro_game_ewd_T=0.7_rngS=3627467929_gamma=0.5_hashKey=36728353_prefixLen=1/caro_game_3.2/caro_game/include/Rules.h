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
     * @brief Check if the current board state results in a win
     * 
     * Evaluates the current game board to determine if there is a winner
     * based on standard Tic-Tac-Toe win conditions (three in a row).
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
     * @brief Validate if a move at the specified position is legal
     * 
     * Checks if placing a mark at the given position is valid
     * according to game rules (within bounds and not occupied).
     * 
     * @param position The position (0-8) to validate
     * @return true if the position is valid for a move
     * @return false otherwise
     */
    bool is_valid_move(int position) const;

private:
    // Prevent copying to avoid state management issues
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
};

#endif // TICTACTOE_RULES_H