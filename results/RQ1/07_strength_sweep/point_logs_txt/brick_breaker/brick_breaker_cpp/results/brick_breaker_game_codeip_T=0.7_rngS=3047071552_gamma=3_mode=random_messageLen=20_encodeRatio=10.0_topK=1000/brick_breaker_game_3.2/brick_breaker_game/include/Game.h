#ifndef GAME_H
#define GAME_H

#include <string>

// Forward declarations for domain entities
class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

/**
 * @brief Game class orchestrates the main game loop and manages
 *        the interaction between game entities.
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
     * @return std::string Exit status message
     */
    std::string run();

private:
    // Game entities
    Ball* ball_;
    Paddle* paddle_;
    Brick* brick_;
    Collision* collision_;
    Score* score_;

    // Private helper methods
    void initializeGame();
    void updateGameState();
    void render();
    bool isGameOver() const;
};

#endif // GAME_H