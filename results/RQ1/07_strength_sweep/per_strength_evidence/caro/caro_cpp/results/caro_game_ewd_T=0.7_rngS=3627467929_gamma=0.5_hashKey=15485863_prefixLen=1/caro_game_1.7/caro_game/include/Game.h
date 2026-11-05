#ifndef TICTACTOE_GAME_H
#define TICTACTOE_GAME_H

#include "Player.h"
#include "Rules.h"
#include <memory>

class Game {
public:
    // Constructor initializes the game components
    Game();
    
    // Destructor
    ~Game();
    
    // Start the game
    void start_game();
    
    // End the game
    void end_game();

private:
    // Player instances
    Player player1_;
    Player player2_;
    
    // Rules instance
    Rules rules_;
};

#endif // TICTACTOE_GAME_H