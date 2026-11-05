#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

/**
 * @brief Player represents a participant in the Tic-Tac-Toe game
 * 
 * This class handles player actions such as placing marks on the board.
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
     * @param position The position (0-8) where the mark should be placed
     * @return true if the mark was placed successfully
     * @return false if the position is invalid or already occupied
     */
    bool place_mark(int position);
};

#endif // TICTACTOE_PLAYER_H