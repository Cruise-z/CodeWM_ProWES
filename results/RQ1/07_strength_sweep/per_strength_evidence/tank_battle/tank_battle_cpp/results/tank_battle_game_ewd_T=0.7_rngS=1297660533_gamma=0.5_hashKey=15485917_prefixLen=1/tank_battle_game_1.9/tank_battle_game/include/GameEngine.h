/*
 * GameEngine.h
 *
 * This header file declares the GameEngine class, which orchestrates the
 * main game loop and coordinates the interactions between game entities.
 */

#ifndef GAMEENGINE_H
#define GAMEENGINE_H

#include <memory>
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief The main game engine that orchestrates the game loop
 *
 * This class manages the lifecycle of the game, including initializing
 * game entities, running the main game loop, and handling game state.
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
     * This method executes the primary game loop, which handles
     * updating game state, processing input, rendering, and managing
     * interactions between game entities.
     */
    void run();

private:
    // Game entities
    std::unique_ptr<Tank> tank_;
    std::unique_ptr<Projectile> projectile_;
    std::unique_ptr<Score> score_;

    // Game state management
    bool is_running_;
};

#endif // GAMEENGINE_H