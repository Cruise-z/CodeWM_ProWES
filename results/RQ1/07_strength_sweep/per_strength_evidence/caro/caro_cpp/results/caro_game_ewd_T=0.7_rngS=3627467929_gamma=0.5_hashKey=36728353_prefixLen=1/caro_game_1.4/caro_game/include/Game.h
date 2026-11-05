#ifndef TICTACTOE_GAME_H
#define TICTACTOE_GAME_H

class Player;
class Rules;

/**
 * @brief Game orchestrates the Tic-Tac-Toe game lifecycle
 * 
 * This class manages the game flow, coordinates between players and rules,
 * and handles the overall game state.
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
     * Initializes the game state and begins the game loop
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

#endif // TICTACTOE_GAME_H