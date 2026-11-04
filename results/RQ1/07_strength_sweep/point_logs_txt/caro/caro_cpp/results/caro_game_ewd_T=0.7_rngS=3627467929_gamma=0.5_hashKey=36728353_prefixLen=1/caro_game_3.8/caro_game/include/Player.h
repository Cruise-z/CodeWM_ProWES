#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

/**
 * @brief Represents a player in the Tic-Tac-Toe game
 * 
 * The Player class handles player-specific actions such as placing marks
 * on the game board. Each player has a unique identifier and can perform
 * moves within the game.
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
     * This function allows a player to place their mark (typically X or O)
     * at a given position on the game board.
     * 
     * @param position The position (0-8) where the mark should be placed
     */
    void place_mark(int position);
};

#endif // TICTACTOE_PLAYER_H