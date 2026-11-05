#ifndef GAMEENGINE_H
#define GAMEENGINE_H

#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <memory>

class GameEngine {
private:
    Tank tank;
    std::unique_ptr<Projectile> projectile;
    Score score;

public:
    GameEngine() = default;
    ~GameEngine() = default;
    
    void run();
};

#endif // GAMEENGINE_H