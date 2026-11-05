#ifndef GAMEENGINE_H
#define GAMEENGINE_H

#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <memory>

class GameEngine {
private:
    Tank tank;
    Score score;

public:
    /**
     * @brief Run the main game loop
     * 
     * This method orchestrates the game lifecycle by handling
     * tank movement, firing, projectile movement, and collision detection.
     */
    void run();
};

#endif // GAMEENGINE_H