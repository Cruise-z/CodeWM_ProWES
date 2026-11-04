#ifndef GAME_H
#define GAME_H

class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

/**
 * @brief Main game orchestration class
 * 
 * The Game class manages the overall game lifecycle, coordinates
 * interactions between game entities, and controls the main game loop.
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
     * This method starts the game and manages the game lifecycle,
     * including updating game state, handling collisions, and rendering.
     */
    void run();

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