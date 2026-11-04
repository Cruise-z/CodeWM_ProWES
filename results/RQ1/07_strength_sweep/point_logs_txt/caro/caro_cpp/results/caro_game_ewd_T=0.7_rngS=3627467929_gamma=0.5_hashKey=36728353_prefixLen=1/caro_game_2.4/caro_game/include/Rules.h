#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Rules encapsulates the logic for determining game outcomes in Tic-Tac-Toe
 * 
 * This class provides methods to check if a player has won the game
 * based on the current state of the board.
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
     * @brief Check if the game has been won by either player
     * 
     * This method evaluates the current board state to determine
     * if there is a winner based on standard Tic-Tac-Toe rules.
     * 
     * @return true if a player has won (three in a row, column, or diagonal)
     * @return false if the game is ongoing or ended in a draw
     */
    bool check_win() const;
};

#endif // TICTACTOE_RULES_H