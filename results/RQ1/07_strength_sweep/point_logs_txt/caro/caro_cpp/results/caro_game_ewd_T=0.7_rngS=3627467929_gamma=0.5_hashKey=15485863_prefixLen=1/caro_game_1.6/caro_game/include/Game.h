#ifndef GAME_H
#define GAME_H

#include <vector>
#include <memory>
#include "Player.h"
#include "Rules.h"

class Game {
private:
    std::unique_ptr<Player> player1;
    std::unique_ptr<Player> player2;
    std::unique_ptr<Rules> rules;

public:
    Game();
    ~Game() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Game(const Game&) = delete;
    Game& operator=(const Game&) = delete;
    
    void start_game();
    void end_game();
};

#endif // GAME_H