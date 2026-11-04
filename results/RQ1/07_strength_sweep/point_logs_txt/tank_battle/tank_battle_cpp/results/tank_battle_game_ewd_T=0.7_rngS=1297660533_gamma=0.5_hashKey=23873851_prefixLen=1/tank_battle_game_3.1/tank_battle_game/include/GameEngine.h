/*
 * GameEngine.h
 * 
 * This header file declares the GameEngine class which orchestrates the main game loop
 * and manages the interaction between game entities like Tank, Projectile, and Score.
 */

#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * GameEngine class
 * 
 * This class is responsible for the main game loop and orchestrating the interactions
 * between the tank, projectiles, and scoring system.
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
     * This method initializes the game state and runs the main loop until the game ends.
     */
    void run();

private:
    // Private member variables to hold game entities
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H