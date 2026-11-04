#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Implements the rules of the Tic-Tac-Toe game
 * 
 * The Rules class encapsulates all game logic related to determining
 * win conditions, draw conditions, and other rule enforcement.
 */
class Rules {
public:
    /**
     * @brief Checks if there is a winning condition on the board
     * 
     * Evaluates the current board state to determine if any player has won.
     * A win occurs when a player has three of their marks in a row,
     * column, or diagonal.
     * 
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const;
};

#endif // TICTACTOE_RULES_H