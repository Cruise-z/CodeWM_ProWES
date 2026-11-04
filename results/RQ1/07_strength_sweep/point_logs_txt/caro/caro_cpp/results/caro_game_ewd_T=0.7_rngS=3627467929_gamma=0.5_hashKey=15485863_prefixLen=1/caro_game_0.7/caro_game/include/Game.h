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
     * @brief Construct a new Game object
     */
    Game();

    /**
     * @brief Destroy the Game object
     */
    ~Game();

    /**
     * @brief Start the game execution
     * 
     * Initializes the game state and begins the gameplay loop
     */
    void start_game();

    /**
     * @brief End the game execution
     * 
     * Cleans up resources and finalizes the game state
     */
    void end_game();

private:
    Player* player1_;  ///< First player in the game
    Player* player2_;  ///< Second player in the game
    Rules* rules_;     ///< Game rules manager
    
    // Disable copy constructor and assignment operator
    Game(const Game&) = delete;
    Game& operator=(const Game&) = delete;
};

#endif // GAME_H