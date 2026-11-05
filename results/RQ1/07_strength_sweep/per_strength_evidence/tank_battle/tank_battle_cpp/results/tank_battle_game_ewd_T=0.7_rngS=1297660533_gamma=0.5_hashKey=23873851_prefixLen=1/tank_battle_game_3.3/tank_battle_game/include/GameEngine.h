/*
 * GameEngine.h
 * 
 * This header file declares the GameEngine class which orchestrates the main game logic.
 * It manages the tank, projectile, and score components during the game lifecycle.
 */

#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * GameEngine class
 * 
 * This class is responsible for the overall game orchestration.
 * It manages the game loop and coordinates interactions between
 * the tank, projectile, and scoring systems.
 */
class GameEngine {
private:
    Tank* tank;          ///< Pointer to the game tank entity
    Projectile* projectile; ///< Pointer to the game projectile entity
    Score* score;        ///< Pointer to the scoring system
    
public:
    /**
     * Constructor for GameEngine
     * Initializes the game components
     */
    GameEngine();
    
    /**
     * Destructor for GameEngine
     * Cleans up dynamically allocated resources
     */
    ~GameEngine();
    
    /**
     * Run method
     * Executes the main game loop
     */
    void run();
};

#endif // GAMEENGINE_H