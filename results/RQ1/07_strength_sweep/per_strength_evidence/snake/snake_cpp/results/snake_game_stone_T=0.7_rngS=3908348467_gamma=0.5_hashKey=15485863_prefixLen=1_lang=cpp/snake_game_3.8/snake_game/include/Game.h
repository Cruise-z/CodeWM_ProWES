#ifndef GAME_H
#define GAME_H

#include <memory>
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

class Game {
public:
    // Constructor initializes game components
    Game();
    
    // Run the main game loop
    void run();
    
private:
    // Game components
    Snake snake_;
    Food food_;
    Map map_;
    Rules rules_;
    
    // Game state variables
    bool game_over_;
    int score_;
};

#endif // GAME_H