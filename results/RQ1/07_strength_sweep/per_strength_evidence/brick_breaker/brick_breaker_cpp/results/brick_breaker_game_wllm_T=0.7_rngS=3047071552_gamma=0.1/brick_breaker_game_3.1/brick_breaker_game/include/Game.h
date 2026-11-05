#ifndef GAME_H
#define GAME_H

class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

/**
 * @brief Main game orchestrator class
 * 
 * This class manages the game lifecycle, coordinates between game entities,
 * and handles the main game loop.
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
     * @brief Run the main game loop
     * 
     * This method initializes the game state and runs the main loop until
     * the game ends.
     * 
     * @return int Exit code of the game
     */
    int run();

private:
    // Game entities
    Ball* ball_;
    Paddle* paddle_;
    Brick* brick_;
    
    // Game rules
    Collision* collision_;
    Score* score_;
};

#endif // GAME_H