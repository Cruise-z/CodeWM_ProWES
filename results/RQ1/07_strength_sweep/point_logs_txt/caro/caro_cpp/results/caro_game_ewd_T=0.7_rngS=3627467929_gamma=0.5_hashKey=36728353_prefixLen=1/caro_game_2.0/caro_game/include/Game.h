#ifndef TICTACTOE_GAME_H
#define TICTACTOE_GAME_H

class Player;
class Rules;

/**
 * @brief Orchestrates the Tic-Tac-Toe game lifecycle
 * 
 * This class manages the overall game flow, including player interactions
 * and rule validation. It coordinates between Player and Rules components.
 */
class Game {
public:
    /**
     * @brief Starts the game execution
     * 
     * Initializes the game state and begins the gameplay loop
     */
    void start_game();

    /**
     * @brief Ends the game execution
     * 
     * Cleans up resources and finalizes the game state
     */
    void end_game();

private:
    Player player1;
    Player player2;
    Rules rules;
};

#endif // TICTACTOE_GAME_H