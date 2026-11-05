#ifndef GAME_H
#define GAME_H

#include "Player.h"
#include "Rules.h"
#include <memory>

class Game {
private:
    std::unique_ptr<Player> player1;
    std::unique_ptr<Player> player2;
    std::unique_ptr<Rules> rules;

public:
    Game();
    ~Game();
    
    void start_game();
    void end_game();
};

#endif // GAME_H