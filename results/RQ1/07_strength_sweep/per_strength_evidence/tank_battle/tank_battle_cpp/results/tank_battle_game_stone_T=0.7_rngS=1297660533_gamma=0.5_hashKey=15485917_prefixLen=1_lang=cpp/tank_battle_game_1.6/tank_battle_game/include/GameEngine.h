/*
 * GameEngine.h
 * 
 * This header file declares the GameEngine class which orchestrates the
 * main game loop and manages the interaction between game entities.
 */

#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief The main game engine that orchestrates the game loop
 * 
 * This class manages the core game logic including tank movement,
 * projectile handling, and score tracking.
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
     * This method executes the primary game loop which handles
     * updating game state, processing input, and rendering.
     */
    void run();

private:
    // Private member variables to hold game entities
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H