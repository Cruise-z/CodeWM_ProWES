#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

/**
 * @brief Represents a player in the Tic-Tac-Toe game
 * 
 * The Player class encapsulates the actions a player can take,
 * specifically placing marks on the game board.
 */
class Player {
public:
    /**
     * @brief Places a mark at the specified position
     * 
     * This function allows a player to place their mark (typically 'X' or 'O')
     * at a given position on the board. The position is expected to be within
     * the valid range for the board (usually 0-8 for a 3x3 board).
     * 
     * @param position The index where the mark should be placed (0-8)
     */
    void place_mark(int position);
};

#endif // TICTACTOE_PLAYER_H