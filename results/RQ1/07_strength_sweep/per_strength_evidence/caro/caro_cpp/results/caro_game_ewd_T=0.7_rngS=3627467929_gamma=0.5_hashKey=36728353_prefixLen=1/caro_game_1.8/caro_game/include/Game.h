#ifndef TICTACTOE_GAME_H
#define TICTACTOE_GAME_H

class Player;
class Rules;

/**
 * @brief Orchestrates the Tic-Tac-Toe game lifecycle
 * 
 * The Game class manages the overall game flow, coordinating between
 * players and rules to execute a complete game session.
 */
class Game {
private:
    Player& player1;  ///< Reference to the first player
    Player& player2;  ///< Reference to the second player
    Rules& rules;     ///< Reference to the game rules engine

public:
    /**
     * @brief Construct a new Game object
     * 
     * @param p1 Reference to the first player
     * @param p2 Reference to the second player
     * @param r Reference to the rules engine
     */
    Game(Player& p1, Player& p2, Rules& r);
    
    /**
     * @brief Start the game execution
     * 
     * Initializes the game and begins the gameplay loop
     */
    void start_game();
    
    /**
     * @brief End the game execution
     * 
     * Cleans up resources and finalizes the game state
     */
    void end_game();
};

#endif // TICTACTOE_GAME_H