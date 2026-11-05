#ifndef GAMEENGINE_H
#define GAMEENGINE_H

/**
 * GameEngine class
 * 
 * This class orchestrates the main game loop and manages the interaction
 * between game entities like Tank, Projectile, and Score.
 */
class GameEngine {
public:
    /**
     * Run the main game loop
     * 
     * This method initializes the game state and runs the main loop
     * until the game ends.
     */
    void run();
};

#endif // GAMEENGINE_H