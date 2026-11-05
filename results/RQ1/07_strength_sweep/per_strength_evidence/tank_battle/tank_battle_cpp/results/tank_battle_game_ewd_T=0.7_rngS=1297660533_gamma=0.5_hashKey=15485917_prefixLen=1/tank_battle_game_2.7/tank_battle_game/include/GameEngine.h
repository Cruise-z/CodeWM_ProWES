/*
 * GameEngine.h
 *
 * This header file defines the interface for the GameEngine class.
 * The GameEngine orchestrates the game loop and manages the interaction
 * between game entities like Tank, Projectile, and Score.
 */

#ifndef GAMEENGINE_H
#define GAMEENGINE_H

#include <memory>
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief The main game engine class that orchestrates the game loop
 *
 * This class manages the core game logic including:
 * - Initializing game entities
 * - Running the main game loop
 * - Coordinating interactions between game objects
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
     * This method starts the game execution and manages the game lifecycle.
     * It handles the coordination between different game components.
     */
    void run();

private:
    // Game entities managed by the engine
    std::unique_ptr<Tank> tank_;
    std::unique_ptr<Projectile> projectile_;
    std::unique_ptr<Score> score_;
};

#endif // GAMEENGINE_H