/*
 * GameEngine.h
 *
 * This header file defines the GameEngine class which orchestrates the
 * overall game logic, including tank movement, projectile handling,
 * and scoring.
 */

#ifndef GAME_ENGINE_H
#define GAME_ENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * GameEngine class
 *
 * This class is responsible for managing the main game loop and
 * coordinating the interactions between different game entities.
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
     * Runs the main game loop
     *
     * This method controls the flow of the game, including updating
     * game state, handling input, and rendering (if applicable).
     */
    void run();

private:
    // Private member variables to hold game entities
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAME_ENGINE_H