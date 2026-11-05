#ifndef GAMEENGINE_H
#define GAMEENGINE_H

#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <memory>

class GameEngine {
public:
    GameEngine();
    ~GameEngine() = default;
    
    void run();
    
private:
    Tank tank_;
    Score score_;
};

#endif // GAMEENGINE_H