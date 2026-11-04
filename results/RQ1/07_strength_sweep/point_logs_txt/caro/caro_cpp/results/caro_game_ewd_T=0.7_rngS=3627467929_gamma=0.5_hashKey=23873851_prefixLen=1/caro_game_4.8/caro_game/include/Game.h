#ifndef GAME_H
#define GAME_H

#include "Player.h"
#include "Rules.h"
#include <array>

class Game {
public:
    Game();
    ~Game();
    
    void start_game();
    void end_game();
    void play_turn();
    bool is_game_over() const;

private:
    Player player1;
    Player player2;
    Rules rules;
    std::array<int, 9> board;
    bool game_over;
};

#endif // GAME_H