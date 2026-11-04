#ifndef GAME_H
#define GAME_H

class Player;
class Rules;

/**
 * @brief Orchestrates the Tic Tac Toe game lifecycle
 * 
 * This class manages the overall game flow, coordinating between
 * players and rules to execute a complete game session.
 */
class Game {
public:
    /**
     * @brief Starts the game execution
     * 
     * Initializes the game state and begins the game loop.
     * This method should be called before any other game operations.
     */
    void start_game();

    /**
     * @brief Ends the game execution
     * 
     * Cleans up resources and finalizes the game state.
     * This method should be called after the game is completed.
     */
    void end_game();

private:
    Player* player1_;  ///< Pointer to the first player
    Player* player2_;  ///< Pointer to the second player
    Rules* rules_;     ///< Pointer to the game rules manager
};

#endif // GAME_H