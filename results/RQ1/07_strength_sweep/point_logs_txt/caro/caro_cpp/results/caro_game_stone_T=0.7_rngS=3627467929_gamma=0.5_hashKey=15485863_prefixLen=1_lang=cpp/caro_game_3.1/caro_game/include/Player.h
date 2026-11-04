#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

/**
 * @brief Represents a player in the Tic-Tac-Toe game
 * 
 * This class encapsulates the behavior of a player, specifically
 * the ability to place marks on the game board.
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
     * @return true if the mark was successfully placed
     * @return false if the position is invalid or already occupied
     */
    bool place_mark(int position);

private:
    // Disable copy constructor and assignment operator
    Player(const Player&) = delete;
    Player& operator=(const Player&) = delete;
};

#endif // TICTACTOE_PLAYER_H