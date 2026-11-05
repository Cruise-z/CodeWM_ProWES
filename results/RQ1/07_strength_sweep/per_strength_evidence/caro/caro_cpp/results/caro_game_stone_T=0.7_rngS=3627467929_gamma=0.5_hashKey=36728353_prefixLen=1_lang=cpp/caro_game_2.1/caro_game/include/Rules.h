#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Implements the rules of the Tic-Tac-Toe game
 * 
 * This class contains all the logic for determining game outcomes,
 * including checking for wins, draws, and validating moves.
 */
class Rules {
public:
    /**
     * @brief Checks if there is a winner in the current game state
     * 
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const;

    /**
     * @brief Checks if the game has ended in a draw
     * 
     * @return true if the game is a draw, false otherwise
     */
    bool check_draw() const;

    /**
     * @brief Validates if a move at the specified position is legal
     * 
     * @param position The position (0-8) to validate
     * @return true if the move is valid, false otherwise
     */
    bool is_valid_move(int position) const;

    /**
     * @brief Updates the game state with a new move
     * 
     * @param position The position (0-8) where the move is made
     * @param player_id The ID of the player making the move (1 or 2)
     * @return true if the move was successfully applied, false otherwise
     */
    bool apply_move(int position, int player_id);

    /**
     * @brief Resets the game state to initial conditions
     */
    void reset_game();

private:
    // Internal representation of the game board
    // Index 0-8 represent positions on the board
    // Value 0 = empty, 1 = player1, 2 = player2
    int board[9] = {0};
};

#endif // TICTACTOE_RULES_H