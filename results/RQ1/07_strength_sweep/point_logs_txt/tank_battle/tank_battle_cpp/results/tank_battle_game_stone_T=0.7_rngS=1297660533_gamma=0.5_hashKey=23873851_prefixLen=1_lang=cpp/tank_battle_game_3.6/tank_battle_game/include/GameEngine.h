#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * GameEngine class
 * 
 * This class orchestrates the game loop and manages the interaction
 * between game entities like Tank, Projectile, and Score.
 */
class GameEngine {
private:
    Tank* tank;
    Projectile* projectile;
    Score* score;

public:
    /**
     * Constructor for GameEngine
     * Initializes game components
     */
    GameEngine();

    /**
     * Destructor for GameEngine
     * Cleans up allocated resources
     */
    ~GameEngine();

    /**
     * Runs the main game loop
     * Orchestrates the flow of the game
     */
    void run();
};

#endif // GAMEENGINE_H