#ifndef RULES_H
#define RULES_H

/**
 * @brief Implements the rules of the Tic Tac Toe game
 * 
 * This class encapsulates the core game rules including win conditions,
 * draw detection, and move validation.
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
     * @return true if there is a winning condition
     * @return false if there is no winner yet
     */
    bool check_win() const;

    /**
     * @brief Check if the game ended in a draw
     * 
     * @return true if the game is a draw
     * @return false if the game is not yet over
     */
    bool check_draw() const;

    /**
     * @brief Validate if a move is allowed at the specified position
     * 
     * @param position The position (0-8) to validate
     * @return true if the move is valid
     * @return false if the move is invalid
     */
    bool is_valid_move(int position) const;

    /**
     * @brief Get the current game state
     * 
     * @return true if the game is still ongoing
     * @return false if the game has ended (win or draw)
     */
    bool is_game_over() const;

private:
    // Disable copy constructor and assignment operator
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
};

#endif // RULES_H