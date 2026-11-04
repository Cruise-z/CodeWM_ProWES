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
     * Evaluates the current board state to determine if a player has won
     * by getting three of their marks in a row (horizontally, vertically, or diagonally).
     * 
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const;

    /**
     * @brief Validate if a move at the specified position is legal
     * 
     * Checks whether placing a mark at the given position is valid
     * according to the game rules (i.e., position is within bounds and 
     * the cell is empty).
     * 
     * @param position The position (0-8) to validate
     * @return true if the move is valid, false otherwise
     */
    bool is_valid_move(int position) const;

    /**
     * @brief Check if the game is a draw
     * 
     * Determines if the game has ended in a draw (i.e., the board is full 
     * and no player has won).
     * 
     * @return true if the game is a draw, false otherwise
     */
    bool is_draw() const;

    /**
     * @brief Get the current board state
     * 
     * Returns the current state of the game board represented as an array
     * where each element corresponds to a position (0-8). 
     * Empty positions are represented by 0, Player 1 by 1, and Player 2 by 2.
     * 
     * @return An array representing the current board state
     */
    int get_board_state() const;

    /**
     * @brief Set a mark at the specified position
     * 
     * Places a mark (typically X or O) at the given position on the board.
     * This function should be called when a valid move is made.
     * 
     * @param position The position (0-8) where the mark should be placed
     * @param player The player ID (1 or 2) who is making the move
     */
    void set_mark(int position, int player);

private:
    static const int BOARD_SIZE = 9;  ///< Size of the Tic-Tac-Toe board (3x3)
    int board_[BOARD_SIZE];           ///< Internal representation of the game board
    
    /**
     * @brief Check for a winning combination
     * 
     * Helper function that checks if a specific player has won by examining
     * all possible winning lines (rows, columns, diagonals).
     * 
     * @param player The player ID (1 or 2) to check for a win
     * @return true if the specified player has won, false otherwise
     */
    bool check_winner(int player) const;

    /**
     * @brief Initialize the board to its starting state
     * 
     * Sets all positions on the board to empty (0).
     */
    void initialize_board();
};

#endif // TICTACTOE_RULES_H