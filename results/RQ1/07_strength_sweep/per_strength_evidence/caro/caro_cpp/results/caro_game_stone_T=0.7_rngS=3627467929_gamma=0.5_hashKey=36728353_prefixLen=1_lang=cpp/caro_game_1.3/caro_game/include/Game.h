#ifndef TICTACTOE_GAME_H
#define TICTACTOE_GAME_H

class Player;
class Rules;

/**
 * @brief Game orchestrates the Tic-Tac-Toe game lifecycle
 * 
 * This class manages the game flow, coordinates between players and rules,
 * and provides the main interface for starting and ending the game.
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
     * This method initiates the game flow by creating players and rules,
     * then proceeds through the game lifecycle.
     */
    void start_game();

    /**
     * @brief End the game execution
     * 
     * This method cleans up resources and finalizes the game state.
     */
    void end_game();

private:
    Player* player1_;  ///< First player in the game
    Player* player2_;  ///< Second player in the game
    Rules* rules_;     ///< Game rules manager
};

#endif // TICTACTOE_GAME_H