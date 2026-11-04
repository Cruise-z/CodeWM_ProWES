#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Rules encapsulates the game rules for Tic Tac Toe
 * 
 * This class handles the core game logic including win conditions,
 * draw detection, and turn management.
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
     * @brief Check if a position is valid (0-8)
     * 
     * @param position The position to validate
     * @return true if the position is valid
     * @return false if the position is invalid
     */
    bool is_valid_position(int position) const;

    /**
     * @brief Check if a position is empty
     * 
     * @param position The position to check
     * @return true if the position is empty
     * @return false if the position is occupied
     */
    bool is_position_empty(int position) const;

    /**
     * @brief Mark a position with a player's symbol
     * 
     * @param position The position to mark
     * @param player_symbol The symbol representing the player ('X' or 'O')
     * @return true if the position was successfully marked
     * @return false if the position was invalid or already occupied
     */
    bool mark_position(int position, char player_symbol);

    /**
     * @brief Get the current board state
     * 
     * @return A const reference to the board array
     */
    const char* get_board() const;

private:
    static constexpr int BOARD_SIZE = 9;
    char board_[BOARD_SIZE];  ///< The game board represented as an array of characters
    
    /**
     * @brief Initialize the board with empty spaces
     */
    void initialize_board();
    
    /**
     * @brief Check for winning combinations
     * 
     * @return true if there is a winner
     * @return false otherwise
     */
    bool check_winner() const;
    
    /**
     * @brief Check for a draw condition
     * 
     * @return true if the game is a draw
     * @return false otherwise
     */
    bool check_for_draw() const;
};

#endif // TICTACTOE_RULES_H