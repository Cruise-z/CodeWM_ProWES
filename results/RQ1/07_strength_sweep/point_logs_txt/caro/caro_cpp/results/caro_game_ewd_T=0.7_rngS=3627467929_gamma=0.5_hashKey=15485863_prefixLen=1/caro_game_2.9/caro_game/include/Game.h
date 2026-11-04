#ifndef GAME_H
#define GAME_H

#include <memory>
#include "Player.h"
#include "Rules.h"

class Game {
public:
    Game();
    ~Game() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Game(const Game&) = delete;
    Game& operator=(const Game&) = delete;
    
    void start_game();
    void end_game();

private:
    std::unique_ptr<Player> player1_;
    std::unique_ptr<Player> player2_;
    std::unique_ptr<Rules> rules_;
};

#endif // GAME_H