#ifndef GAME_H
#define GAME_H

#include "Player.h"
#include "Rules.h"
#include <memory>

class Game {
private:
    Player player1;
    Player player2;
    Rules rules;

public:
    Game();
    ~Game() = default;
    
    // Start the game
    void start_game();
    
    // End the game
    void end_game();
};

#endif // GAME_H