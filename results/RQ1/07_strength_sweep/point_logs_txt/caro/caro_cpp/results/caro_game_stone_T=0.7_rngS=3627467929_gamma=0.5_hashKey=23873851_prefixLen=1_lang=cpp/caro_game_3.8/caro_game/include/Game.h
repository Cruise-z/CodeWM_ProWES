#ifndef GAME_H
#define GAME_H

#include "Player.h"
#include "Rules.h"
#include <memory>

class Game {
private:
    Player player1;
    Player player2;
    Rules rules;

public:
    Game();
    ~Game() = default;
    
    // Disable copy constructor and assignment operator
    Game(const Game&) = delete;
    Game& operator=(const Game&) = delete;
    
    void start_game();
    void end_game();
};

#endif // GAME_H