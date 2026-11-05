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
 * between game entities, and controls the main game loop.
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
     * This method contains the primary game execution logic,
     * including updating game state, handling collisions,
     * and managing the game lifecycle.
     */
    void run();

private:
    // Game entities and systems
    Ball* ball_;
    Paddle* paddle_;
    Brick* brick_;
    Collision* collision_;
    Score* score_;
};

#endif // GAME_H