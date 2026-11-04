#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

/**
 * @brief Represents a player in the Tic-Tac-Toe game
 * 
 * This class handles player-specific actions such as placing marks on the board.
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
     */
    void place_mark(int position);

private:
    // Disable copy constructor and assignment operator
    Player(const Player&) = delete;
    Player& operator=(const Player&) = delete;
};

#endif // TICTACTOE_PLAYER_H