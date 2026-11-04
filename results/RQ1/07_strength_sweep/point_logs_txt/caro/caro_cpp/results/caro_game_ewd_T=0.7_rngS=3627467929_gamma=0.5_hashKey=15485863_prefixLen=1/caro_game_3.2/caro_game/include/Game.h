#ifndef GAME_H
#define GAME_H

#include <memory>
#include "Player.h"
#include "Rules.h"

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
    std::unique_ptr<Player> player1_;
    std::unique_ptr<Player> player2_;
    
    // Rules instance
    std::unique_ptr<Rules> rules_;
};

#endif // GAME_H