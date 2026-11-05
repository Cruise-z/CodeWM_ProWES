#ifndef TICTACTOE_GAME_H
#define TICTACTOE_GAME_H

#include "Player.h"
#include "Rules.h"
#include <memory>

class Game {
private:
    std::unique_ptr<Player> player1_;
    std::unique_ptr<Player> player2_;
    std::unique_ptr<Rules> rules_;

public:
    Game();
    ~Game() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Game(const Game&) = delete;
    Game& operator=(const Game&) = delete;
    
    void start_game();
    void end_game();
};

#endif // TICTACTOE_GAME_H