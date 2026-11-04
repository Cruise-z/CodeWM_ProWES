#ifndef GAMEENGINE_H
#define GAMEENGINE_H

#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

class GameEngine {
private:
    Tank tank;
    Projectile projectile;
    Score score;

public:
    /**
     * Run the main game loop
     * 
     * This method orchestrates the game lifecycle by calling the appropriate
     * methods on the tank, projectile, and score components.
     */
    void run();
};

#endif // GAMEENGINE_H