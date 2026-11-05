#ifndef RULES_H
#define RULES_H

/**
 * @brief Implements the rules of the Tic Tac Toe game
 * 
 * This class contains all the logic for determining game outcomes,
 * including checking for wins, draws, and validating moves.
 */
class Rules {
public:
    /**
     * @brief Checks if there is a winner in the current game state
     * 
     * Evaluates the current board state to determine if any player has won.
     * A win occurs when a player has three of their marks in a row,
     * column, or diagonal.
     * 
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const;

    /**
     * @brief Checks if the game is a draw
     * 
     * Determines if the game has ended in a draw, meaning all positions
     * on the board are filled with no winner.
     * 
     * @return true if the game is a draw, false otherwise
     */
    bool is_draw() const;

    /**
     * @brief Validates if a move is legal
     * 
     * Checks whether placing a mark at the specified position is allowed.
     * A move is valid if the position is within bounds (0-8) and the
     * position is currently empty.
     * 
     * @param position The position (0-8) to validate
     * @return true if the move is valid, false otherwise
     */
    bool is_valid_move(int position) const;
};

#endif // RULES_H