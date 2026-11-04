#include "Rules.h"

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    initialize_board();
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() {
    // No dynamic memory allocated, so nothing to clean up
}

/**
 * @brief Initialize the board to empty state
 */
void Rules::initialize_board() {
    for (int i = 0; i < BOARD_SIZE; ++i) {
        board_[i] = 0; // 0 represents an empty cell
    }
}

/**
 * @brief Check if the current board state results in a win
 * 
 * Evaluates the current game board to determine if there is a winner.
 * 
 * @return true if there is a winning condition
 * @return false otherwise
 */
bool Rules::check_win() const {
    return check_winning_combinations();
}

/**
 * @brief Validate if a move is legal
 * 
 * Checks whether placing a mark at the specified position is valid.
 * 
 * @param position The position (0-8) to validate
 * @return true if the move is valid
 * @return false otherwise
 */
bool Rules::is_valid_move(int position) const {
    // Check if position is within valid range
    if (position < 0 || position >= BOARD_SIZE) {
        return false;
    }
    
    // Check if the position is already occupied
    return board_[position] == 0;
}

/**
 * @brief Get the current board state
 * 
 * Returns the internal representation of the game board.
 * 
 * @return An array representing the board state
 */
const int* Rules::get_board() const {
    return board_;
}

/**
 * @brief Place a mark on the board
 * 
 * Updates the board with a player's mark at the specified position.
 * 
 * @param position The position (0-8) where the mark should be placed
 * @param player The player identifier (1 or 2)
 */
void Rules::place_mark(int position, int player) {
    if (is_valid_move(position) && (player == 1 || player == 2)) {
        board_[position] = player;
    }
}

/**
 * @brief Check for winning combinations
 * 
 * Evaluates all possible winning lines on the board.
 * 
 * @return true if a winning combination exists
 * @return false otherwise
 */
bool Rules::check_winning_combinations() const {
    // Define all possible winning combinations (rows, columns, diagonals)
    const int winning_combinations[8][3] = {
        {0, 1, 2}, // top row
        {3, 4, 5}, // middle row
        {6, 7, 8}, // bottom row
        {0, 3, 6}, // left column
        {1, 4, 7}, // middle column
        {2, 5, 8}, // right column
        {0, 4, 8}, // diagonal from top-left to bottom-right
        {2, 4, 6}  // diagonal from top-right to bottom-left
    };
    
    // Check each winning combination
    for (int i = 0; i < 8; ++i) {
        int pos1 = winning_combinations[i][0];
        int pos2 = winning_combinations[i][1];
        int pos3 = winning_combinations[i][2];
        
        // If all three positions have the same non-zero value, we have a winner
        if (board_[pos1] != 0 && 
            board_[pos1] == board_[pos2] && 
            board_[pos1] == board_[pos3]) {
            return true;
        }
    }
    
    return false;
}