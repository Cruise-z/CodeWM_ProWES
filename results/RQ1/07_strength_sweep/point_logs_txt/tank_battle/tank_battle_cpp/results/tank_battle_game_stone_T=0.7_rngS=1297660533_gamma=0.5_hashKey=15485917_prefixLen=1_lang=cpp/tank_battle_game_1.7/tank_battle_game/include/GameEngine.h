/*
 * GameEngine.h
 * 
 * This header file declares the interface for the GameEngine class,
 * which orchestrates the main game loop and coordinates between
 * tank, projectile, and score components.
 */

#ifndef GAME_ENGINE_H
#define GAME_ENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief The main game engine that orchestrates the game loop
 * 
 * This class manages the overall game state and coordinates
 * interactions between the tank, projectile, and scoring systems.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object
     */
    GameEngine();

    /**
     * @brief Destroy the GameEngine object
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop
     * 
     * This method executes the primary game loop, handling
     * tank movement, firing, projectile updates, and collision detection.
     */
    void run();

private:
    // Private members to hold game components
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAME_ENGINE_H