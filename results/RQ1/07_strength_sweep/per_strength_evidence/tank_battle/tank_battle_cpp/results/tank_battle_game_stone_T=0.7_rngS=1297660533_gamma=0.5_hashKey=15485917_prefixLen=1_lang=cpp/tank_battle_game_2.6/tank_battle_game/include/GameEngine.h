/*
 * GameEngine.h
 * 
 * This file declares the GameEngine class which orchestrates the game loop
 * and manages the interaction between game entities.
 */

#ifndef GAME_ENGINE_H
#define GAME_ENGINE_H

#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief The main game engine that coordinates all game components
 * 
 * This class manages the game lifecycle, including initialization,
 * updating game state, and handling game events.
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
     * This method starts the game loop and manages the flow of the game
     * until it ends.
     */
    void run();

private:
    // Game entities
    Tank tank_;
    Projectile projectile_;
    Score score_;
};

#endif // GAME_ENGINE_H