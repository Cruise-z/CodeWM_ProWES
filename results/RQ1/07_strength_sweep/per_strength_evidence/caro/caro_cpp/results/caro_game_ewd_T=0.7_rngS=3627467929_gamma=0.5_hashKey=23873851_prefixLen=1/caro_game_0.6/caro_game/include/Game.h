#ifndef TICTACTOE_GAME_H
#define TICTACTOE_GAME_H

class Player;
class Rules;

/**
 * @brief Game orchestrates the Tic-Tac-Toe game lifecycle
 * 
 * This class manages the game state, coordinates player actions,
 * and enforces game rules.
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
     * @brief Start the game
     * 
     * Initializes the game state and begins play
     */
    void start_game();

    /**
     * @brief End the game
     * 
     * Cleans up game resources and concludes the match
     */
    void end_game();

private:
    Player* player1_;  ///< First player
    Player* player2_;  ///< Second player
    Rules* rules_;     ///< Game rules enforcement
};

#endif // TICTACTOE_GAME_H