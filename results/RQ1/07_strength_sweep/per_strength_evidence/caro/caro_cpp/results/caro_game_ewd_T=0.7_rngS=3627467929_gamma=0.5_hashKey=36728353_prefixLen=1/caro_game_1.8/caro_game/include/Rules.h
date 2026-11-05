#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * @brief Implements the game rules for Tic-Tac-Toe
 * 
 * The Rules class contains all the logic for determining win conditions,
 * valid moves, and other game rules that govern the Tic-Tac-Toe gameplay.
 */
class Rules {
public:
    /**
     * @brief Check if there is a winner in the current game state
     * 
     * Evaluates the current board state to determine if any player has won
     * by getting three of their marks in a row (horizontally, vertically, or diagonally).
     * 
     * @return true if there is a winner, false otherwise
     */
    bool check_win();
    
    /**
     * @brief Check if the game is a draw
     * 
     * Determines if the game has ended in a draw (i.e., the board is full
     * and no player has won).
     * 
     * @return true if the game is a draw, false otherwise
     */
    bool is_draw();
    
    /**
     * @brief Check if a move is valid
     * 
     * Validates whether placing a mark at the specified position is allowed
     * according to the current game state.
     * 
     * @param position The position (0-8) to check for validity
     * @return true if the move is valid, false otherwise
     */
    bool is_valid_move(int position);
    
    /**
     * @brief Get the current board state
     * 
     * Returns the current state of the game board represented as an array
     * where each element corresponds to a position on the board.
     * 
     * @return An array representing the current board state
     */
    char get_board_state()[9];
    
    /**
     * @brief Make a move on the board
     * 
     * Places a mark (typically 'X' or 'O') at the specified position
     * if the move is valid.
     * 
     * @param position The position (0-8) where the mark should be placed
     * @param mark The mark to place ('X' or 'O')
     * @return true if the move was successfully made, false otherwise
     */
    bool make_move(int position, char mark);
};

#endif // TICTACTOE_RULES_H