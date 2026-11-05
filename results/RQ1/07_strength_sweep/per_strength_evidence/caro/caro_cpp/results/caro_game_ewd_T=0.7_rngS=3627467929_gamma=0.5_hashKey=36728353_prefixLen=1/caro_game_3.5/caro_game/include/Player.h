#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

/**
 * @brief Represents a player in the Tic-Tac-Toe game
 * 
 * The Player class encapsulates the behavior of a game player,
 * specifically the ability to place marks on the game board.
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
     * This function allows the player to place their mark (typically 'X' or 'O')
     * at a given position on the game board.
     * 
     * @param position The position (0-8) where the mark should be placed
     */
    void place_mark(int position);

private:
    // Prevent copying to avoid resource management issues
    Player(const Player&) = delete;
    Player& operator=(const Player&) = delete;
};

#endif // TICTACTOE_PLAYER_H