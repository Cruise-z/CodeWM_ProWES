/*
 * GameEngine.h
 *
 * This header file defines the GameEngine class which orchestrates the
 * overall game logic, including tank movement, projectile handling, and scoring.
 */

#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * GameEngine class
 *
 * This class is responsible for managing the main game loop and coordinating
 * the interactions between different game entities like Tank, Projectile, and Score.
 */
class GameEngine {
private:
    Tank* tank_;          ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the game projectile entity
    Score* score_;        ///< Pointer to the scoring system

public:
    /**
     * Constructor for GameEngine
     *
     * Initializes the game engine with default null pointers for game entities.
     */
    GameEngine();

    /**
     * Destructor for GameEngine
     *
     * Cleans up dynamically allocated resources.
     */
    ~GameEngine();

    /**
     * Run the main game loop
     *
     * This method contains the primary game loop that controls the flow
     * of the game, calling necessary methods on game entities.
     */
    void run();
};

#endif // GAMEENGINE_H