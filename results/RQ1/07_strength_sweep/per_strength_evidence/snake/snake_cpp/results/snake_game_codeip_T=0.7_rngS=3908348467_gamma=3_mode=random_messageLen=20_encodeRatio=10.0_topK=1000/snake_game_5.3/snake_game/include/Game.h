#ifndef GAME_H
#define GAME_H

#include <memory>
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

class Game {
public:
    // Constructor initializes the game components
    Game();
    
    // Run method orchestrates the game loop
    void run();
    
private:
    // Game components
    Snake snake_;
    Food food_;
    Map map_;
    Rules rules_;
    
    // Game state
    bool is_game_over_;
};

#endif // GAME_H