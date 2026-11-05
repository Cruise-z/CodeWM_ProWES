#ifndef PLAYER_H
#define PLAYER_H

/**
 * @brief Represents a player in the Tic Tac Toe game
 * 
 * This class encapsulates the behavior of a player, specifically
 * the ability to place marks on the game board.
 */
class Player {
public:
    /**
     * @brief Places a mark at the specified position
     * 
     * This method allows a player to place their mark (typically 'X' or 'O')
     * at a given position on the game board.
     * 
     * @param position The position (0-8) where the mark should be placed
     */
    void place_mark(int position);
};

#endif // PLAYER_H