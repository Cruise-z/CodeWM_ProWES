#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Implements the rules and win conditions for Tic-Tac-Toe
 * 
 * This class contains all the logic for determining valid moves,
 * checking for win conditions, and managing the game state according
 * to standard Tic-Tac-Toe rules.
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
     * @brief Check if the game is a draw (no more valid moves)
     * 
     * @return true if the game is a draw
     * @return false if there are still valid moves available
     */
    bool check_draw() const;

    /**
     * @brief Check if a move at the given position is valid
     * 
     * @param position The position (0-8) to check
     * @return true if the position is valid and unoccupied
     * @return false if the position is invalid or already occupied
     */
    bool is_valid_move(int position) const;

    /**
     * @brief Get the current state of the board
     * 
     * @return const int* Pointer to the board array (size 9)
     */
    const int* get_board_state() const;

    /**
     * @brief Set the board state for testing purposes
     * 
     * @param board Array of 9 integers representing the board state
     */
    void set_board_state(const int board[9]);

private:
    static const int BOARD_SIZE = 9;
    static const int EMPTY = 0;
    static const int PLAYER_X = 1;
    static const int PLAYER_O = -1;
    
    int board_[BOARD_SIZE];  ///< Internal representation of the game board
    
    /**
     * @brief Check if a player has won horizontally
     * 
     * @param player The player to check (PLAYER_X or PLAYER_O)
     * @return true if the player has won horizontally
     * @return false otherwise
     */
    bool check_horizontal_win(int player) const;
    
    /**
     * @brief Check if a player has won vertically
     * 
     * @param player The player to check (PLAYER_X or PLAYER_O)
     * @return true if the player has won vertically
     * @return false otherwise
     */
    bool check_vertical_win(int player) const;
    
    /**
     * @brief Check if a player has won diagonally
     * 
     * @param player The player to check (PLAYER_X or PLAYER_O)
     * @return true if the player has won diagonally
     * @return false otherwise
     */
    bool check_diagonal_win(int player) const;
};

#endif // TICTACTOE_RULES_H