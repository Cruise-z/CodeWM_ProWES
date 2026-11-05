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
    
    // Start the game by initializing players and rules
    void start_game();
    
    // End the game
    void end_game();

private:
    // Player instances for the two players
    Player player1_;
    Player player2_;
    
    // Rules instance for game logic
    Rules rules_;
};

#endif // TICTACTOE_GAME_H