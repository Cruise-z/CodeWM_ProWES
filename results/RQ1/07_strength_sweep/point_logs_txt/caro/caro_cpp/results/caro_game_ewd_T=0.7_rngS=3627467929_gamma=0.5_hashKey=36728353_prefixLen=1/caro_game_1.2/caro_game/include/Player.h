#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

/**
 * @brief Player represents a participant in the Tic-Tac-Toe game
 * 
 * This class encapsulates the behavior of a player, specifically the ability
 * to place marks on the game board at specified positions.
 */
class Player {
public:
    /**
     * @brief Construct a new Player object
     */
    Player();

    /**
     * @brief Destroy the Player object
     */
    ~Player();

    /**
     * @brief Place a mark at the specified position
     * 
     * This method allows a player to place their mark on the game board
     * at the given position. The position is expected to be within valid
     * range (typically 0-8 for a 3x3 board).
     * 
     * @param position The position where the mark should be placed
     */
    void place_mark(int position);
};

#endif // TICTACTOE_PLAYER_H