#ifndef GAME_H
#define GAME_H

#include <vector>
#include "Player.h"
#include "Rules.h"

class Game {
private:
    Player player1;
    Player player2;
    Rules rules;

public:
    Game();
    ~Game() = default;
    
    void start_game();
    void end_game();
};

#endif // GAME_H