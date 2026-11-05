#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages game entities.
 * 
 * The GameEngine class is responsible for coordinating the game's lifecycle,
 * managing the tank, projectile, and score objects, and controlling the main
 * game loop execution.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     * 
     * Initializes the game engine with default game state.
     */
    GameEngine();

    /**
     * @brief Destroys the GameEngine instance.
     * 
     * Cleans up any resources held by the game engine.
     */
    ~GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which handles updating game state,
     * processing input, rendering, and managing interactions between
     * game entities.
     */
    void run();

private:
    Tank* tank_;          //!< Pointer to the game's tank entity
    Projectile* projectile_; //!< Pointer to the current projectile
    Score* score_;        //!< Pointer to the scoring system
    
    /**
     * @brief Updates the game state.
     * 
     * Handles logic for moving the tank, updating projectiles,
     * checking collisions, and updating the score.
     */
    void update();
    
    /**
     * @brief Renders the current game state.
     * 
     * Responsible for drawing the game elements to the screen.
     * In a headless environment, this might be a no-op.
     */
    void render();
};

#endif // GAMEENGINE_H