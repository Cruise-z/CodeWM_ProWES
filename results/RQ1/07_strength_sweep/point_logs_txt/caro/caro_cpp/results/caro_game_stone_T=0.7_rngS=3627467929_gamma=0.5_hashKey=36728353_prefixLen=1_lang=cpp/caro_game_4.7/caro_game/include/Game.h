#ifndef TICTACTOE_GAME_H
#define TICTACTOE_GAME_H

#include "Player.h"
#include "Rules.h"
#include <vector>

class Game {
public:
    Game();
    ~Game();

    void start_game();
    void end_game();

private:
    Player player1_;
    Player player2_;
    Rules rules_;
    std::vector<int> board_;
};

#endif // TICTACTOE_GAME_H