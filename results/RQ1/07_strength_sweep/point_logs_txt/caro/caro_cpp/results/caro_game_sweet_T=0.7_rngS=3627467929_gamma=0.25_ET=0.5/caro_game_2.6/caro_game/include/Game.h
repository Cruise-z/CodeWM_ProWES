#ifndef TICTACTOE_GAME_H
#define TICTACTOE_GAME_H

#include "Player.h"
#include "Rules.h"
#include <memory>

class Game {
public:
    Game();
    ~Game();

    void start_game();
    void end_game();

private:
    std::unique_ptr<Player> player1_;
    std::unique_ptr<Player> player2_;
    std::unique_ptr<Rules> rules_;
};

#endif // TICTACTOE_GAME_H