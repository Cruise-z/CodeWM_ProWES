#ifndef GAME_H
#define GAME_H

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
    // Player instances
    Player player1_;
    Player player2_;
    
    // Rules instance
    Rules rules_;
    
    // Current player (1 or 2)
    int current_player_;
};

#endif // GAME_H