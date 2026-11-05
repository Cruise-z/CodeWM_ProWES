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
    GameEngine();
    ~GameEngine() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    GameEngine(const GameEngine&) = delete;
    GameEngine& operator=(const GameEngine&) = delete;
    
    void run();
};

#endif // GAMEENGINE_H