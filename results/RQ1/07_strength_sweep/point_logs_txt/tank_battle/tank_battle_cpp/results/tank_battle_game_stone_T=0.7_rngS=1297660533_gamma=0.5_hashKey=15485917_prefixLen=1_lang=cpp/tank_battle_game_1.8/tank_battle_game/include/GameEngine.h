/*
 * GameEngine.h
 * 
 * This header file declares the interface for the GameEngine class,
 * which orchestrates the main game loop and manages game entities.
 */

#ifndef GAMEENGINE_H
#define GAMEENGINE_H

#include <memory>
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief The main game engine that orchestrates the game lifecycle
 * 
 * This class manages the core game loop, coordinates between different
 * game entities, and handles the overall game state.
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
     * This method executes the primary game loop, handling updates
     * and rendering until the game ends.
     */
    void run();

private:
    // Game entities
    Tank tank_;
    std::unique_ptr<Projectile> projectile_;
    Score score_;
};

#endif // GAMEENGINE_H