#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Manages the rules and win conditions for the Tic-Tac-Toe game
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
     * @brief Check if there is a winner in the current game state
     * 
     * Evaluates the current board state to determine if a player has won.
     * 
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const;

    /**
     * @brief Validate if a move at the specified position is legal
     * 
     * Checks whether placing a mark at the given position is valid
     * according to the game rules.
     * 
     * @param position The position (0-8) to validate
     * @return true if the move is valid, false otherwise
     */
    bool is_valid_move(int position) const;

    /**
     * @brief Get the current board state
     * 
     * Returns the current state of the game board, represented as an array
     * where each element corresponds to a position on the board.
     * 
     * @return A constant reference to the board state array
     */
    const int* get_board_state() const;

    /**
     * @brief Place a mark on the board at the specified position
     * 
     * Updates the board state by placing a mark (typically 1 for player1,
     * -1 for player2) at the given position.
     * 
     * @param position The position (0-8) where the mark should be placed
     * @param mark The mark to place (1 for player1, -1 for player2)
     */
    void place_mark(int position, int mark);

private:
    static constexpr int BOARD_SIZE = 9;  ///< Size of the Tic-Tac-Toe board
    int board_[BOARD_SIZE];               ///< Internal representation of the game board
};

#endif // TICTACTOE_RULES_H