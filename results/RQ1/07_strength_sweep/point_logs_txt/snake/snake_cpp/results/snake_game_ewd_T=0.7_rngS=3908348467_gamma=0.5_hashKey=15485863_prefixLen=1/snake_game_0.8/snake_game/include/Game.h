#ifndef GAME_H
#define GAME_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

class Game {
private:
    Snake snake;
    Food food;
    Map map;
    Rules rules;

public:
    Game();
    ~Game() = default;
    
    void run();
};

#endif // GAME_H