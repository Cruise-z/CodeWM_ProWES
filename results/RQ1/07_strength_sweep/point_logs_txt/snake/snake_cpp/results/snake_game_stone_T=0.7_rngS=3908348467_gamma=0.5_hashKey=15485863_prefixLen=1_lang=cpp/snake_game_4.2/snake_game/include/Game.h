#ifndef GAME_H
#define GAME_H

#include <memory>
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

class Game {
public:
    Game();
    ~Game() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Game(const Game&) = delete;
    Game& operator=(const Game&) = delete;
    
    void run();

private:
    std::unique_ptr<Snake> snake_;
    std::unique_ptr<Food> food_;
    std::unique_ptr<Map> map_;
    std::unique_ptr<Rules> rules_;
};

#endif // GAME_H