#ifndef GAME_H
#define GAME_H

#include <string>

// Forward declarations to avoid including full headers
class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

/**
 * @brief Main game orchestration class
 * 
 * This class manages the overall game lifecycle, including
 * initializing game objects, running the main game loop,
 * and handling game state transitions.
 */
class Game {
private:
    Ball* ball;          ///< Pointer to the game ball object
    Paddle* paddle;      ///< Pointer to the game paddle object
    Brick* brick;        ///< Pointer to the game brick object
    Collision* collision;///< Pointer to the collision handler
    Score* score;        ///< Pointer to the score manager
    
public:
    /**
     * @brief Construct a new Game object
     * 
     * Initializes all game components and sets up the initial game state.
     */
    Game();
    
    /**
     * @brief Destroy the Game object
     * 
     * Cleans up dynamically allocated memory for game components.
     */
    ~Game();
    
    /**
     * @brief Run the main game loop
     * 
     * Executes the primary game loop which handles:
     * - Updating game objects
     * - Checking for collisions
     * - Managing game state
     * - Rendering (if applicable)
     * 
     * @return std::string Status message indicating successful execution
     */
    std::string run();
};

#endif // GAME_H