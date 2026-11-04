#ifndef GAME_H
#define GAME_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

class Game {
private:
    Snake snake_;
    Food food_;
    Map map_;
    Rules rules_;

public:
    Game();
    ~Game() = default;
    
    void run();
};

#endif // GAME_H