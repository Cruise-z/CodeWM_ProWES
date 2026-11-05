#ifndef GAME_H
#define GAME_H

class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

/**
 * @brief Main game class that orchestrates the game loop and manages game entities.
 * 
 * This class handles the overall game flow, including initializing game objects,
 * running the game loop, and managing interactions between game entities.
 */
class Game {
public:
    /**
     * @brief Construct a new Game object
     * 
     * Initializes all game components including ball, paddle, bricks, collision detector,
     * and score manager.
     */
    Game();

    /**
     * @brief Run the main game loop
     * 
     * Executes the game loop which handles updating game state, detecting collisions,
     * rendering (if applicable), and managing the game lifecycle.
     * 
     * @return int Exit code of the game
     */
    int run();

private:
    // Game entities and systems
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;
};

#endif // GAME_H