#ifndef GAME_H
#define GAME_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <memory>

class Game {
public:
    Game();
    ~Game() = default;
    
    void run();

private:
    Snake snake_;
    Food food_;
    Map map_;
    Rules rules_;
    
    static constexpr int kDefaultWidth = 20;
    static constexpr int kDefaultHeight = 20;
};

#endif // GAME_H