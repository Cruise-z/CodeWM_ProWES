#ifndef TICTACTOE_GAME_H
#define TICTACTOE_GAME_H

class Player;
class Rules;

/**
 * @brief Orchestrates the Tic-Tac-Toe game lifecycle
 * 
 * The Game class manages the overall game flow, coordinating between
 * players and rules to determine game state and outcomes.
 */
class Game {
public:
    /**
     * @brief Starts the game execution
     * 
     * Initializes the game state and begins the gameplay loop.
     * This method should be called before any other game operations.
     */
    void start_game();

    /**
     * @brief Ends the game execution
     * 
     * Cleans up resources and finalizes the game state.
     * Should be called when the game is concluded.
     */
    void end_game();

private:
    Player* player1_;
    Player* player2_;
    Rules* rules_;
};

#endif // TICTACTOE_GAME_H