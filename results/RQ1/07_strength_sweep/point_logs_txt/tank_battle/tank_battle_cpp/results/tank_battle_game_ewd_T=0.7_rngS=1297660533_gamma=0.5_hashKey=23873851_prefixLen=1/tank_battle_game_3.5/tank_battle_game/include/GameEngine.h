/*
 * GameEngine.h
 *
 * This header file defines the GameEngine class which orchestrates the
 * overall game logic, including tank movement, projectile handling,
 * and scoring.
 */

#ifndef GAME_ENGINE_H
#define GAME_ENGINE_H

#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * GameEngine class
 *
 * This class is responsible for managing the game lifecycle and
 * coordinating interactions between game entities.
 */
class GameEngine {
public:
    /**
     * Constructor for GameEngine
     */
    GameEngine();

    /**
     * Destructor for GameEngine
     */
    ~GameEngine();

    /**
     * Run the main game loop
     *
     * This method controls the flow of the game, including updating
     * game state, handling user input, and rendering (if applicable).
     */
    void run();

private:
    // Game entities
    Tank tank_;
    Projectile projectile_;
    Score score_;
};

#endif // GAME_ENGINE_H