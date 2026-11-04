#ifndef GAME_H
#define GAME_H

#include "Player.h"
#include "Rules.h"
#include <vector>

class Game {
private:
    Player player1;
    Player player2;
    Rules rules;
    std::vector<std::vector<int>> board;

public:
    Game();
    ~Game() = default;
    
    void start_game();
    void end_game();
};

#endif // GAME_H