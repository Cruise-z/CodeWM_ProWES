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
    bool is_game_over;

public:
    Game();
    ~Game() = default;
    
    void start_game();
    void end_game();
};

#endif // GAME_H