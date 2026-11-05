#ifndef TICTACTOE_GAME_H
#define TICTACTOE_GAME_H

#include "Player.h"
#include "Rules.h"
#include <memory>

class Game {
public:
    // Constructor
    Game();
    
    // Destructor
    ~Game();
    
    // Start the game
    void start_game();
    
    // End the game
    void end_game();

private:
    // Player objects
    Player player1_;
    Player player2_;
    
    // Rules object
    Rules rules_;
    
    // Game state tracking
    bool game_active_;
};

#endif // TICTACTOE_GAME_H