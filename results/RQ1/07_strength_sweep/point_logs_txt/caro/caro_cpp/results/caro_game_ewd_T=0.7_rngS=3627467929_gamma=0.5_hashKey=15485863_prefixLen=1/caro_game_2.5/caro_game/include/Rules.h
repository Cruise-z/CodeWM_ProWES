#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Implements the rules of the Tic-Tac-Toe game
 * 
 * This class contains all the logic for determining game outcomes,
 * including win conditions, draw conditions, and valid moves.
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
     * @brief Check if there is a winning condition on the board
     * 
     * @return true if there is a winner
     * @return false if there is no winner yet
     */
    bool check_win() const;

    /**
     * @brief Check if the game is a draw
     * 
     * @return true if the game is a draw
     * @return false if the game is not a draw
     */
    bool check_draw() const;

    /**
     * @brief Validate if a move at the given position is legal
     * 
     * @param position The position (0-8) to validate
     * @return true if the move is valid
     * @return false if the move is invalid
     */
    bool is_valid_move(int position) const;

private:
    // Board state - 9 positions for a 3x3 grid
    // 0 = empty, 1 = player1 mark, 2 = player2 mark
    int board_[9] = {0};  ///< Internal representation of the game board

    // Disable copy constructor and assignment operator
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
};

#endif // TICTACTOE_RULES_H