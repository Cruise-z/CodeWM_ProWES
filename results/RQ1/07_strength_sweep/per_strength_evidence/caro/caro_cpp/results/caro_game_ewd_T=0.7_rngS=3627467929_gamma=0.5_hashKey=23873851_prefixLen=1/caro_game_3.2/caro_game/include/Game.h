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
    void play_turn(int position);
    
private:
    Player player1;
    Player player2;
    Rules rules;
    std::array<int, 9> board;
    bool game_over;
    int current_player;
};

#endif // GAME_H