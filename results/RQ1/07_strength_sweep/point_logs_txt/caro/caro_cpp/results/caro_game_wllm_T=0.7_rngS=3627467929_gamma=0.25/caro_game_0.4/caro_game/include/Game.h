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
    std::vector<int> board;

public:
    Game();
    ~Game();
    
    void start_game();
    void end_game();
    void play_turn(int position);
    bool is_game_over() const;
};

#endif // GAME_H