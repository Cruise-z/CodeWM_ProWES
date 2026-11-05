#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Implements the rules of the Tic-Tac-Toe game
 * 
 * This class encapsulates all game rules including win conditions,
 * draw conditions, and turn management. It provides methods to validate
 * moves and determine the game outcome.
 */
class Rules {
public:
    /**
     * @brief Checks if there is a winner in the current game state
     * 
     * @return true if there is a winning condition, false otherwise
     */
    bool check_win() const;

    /**
     * @brief Checks if the game ended in a draw
     * 
     * @return true if the board is full and no player has won, false otherwise
     */
    bool check_draw() const;

    /**
     * @brief Validates if a move is legal
     * 
     * @param position The position (0-8) to check
     * @return true if the position is valid and empty, false otherwise
     */
    bool is_valid_move(int position) const;

    /**
     * @brief Updates the game state with a new move
     * 
     * @param position The position (0-8) where the mark is placed
     * @param player_id The ID of the player making the move (1 or 2)
     */
    void make_move(int position, int player_id);

    /**
     * @brief Resets the game rules to initial state
     * 
     * Clears the board and resets all internal state
     */
    void reset();

private:
    // Internal representation of the game board
    // 0 = empty, 1 = player1, 2 = player2
    int board[9] = {0};
    
    // Tracks whose turn it currently is (1 or 2)
    int current_player = 1;
};

#endif // TICTACTOE_RULES_H