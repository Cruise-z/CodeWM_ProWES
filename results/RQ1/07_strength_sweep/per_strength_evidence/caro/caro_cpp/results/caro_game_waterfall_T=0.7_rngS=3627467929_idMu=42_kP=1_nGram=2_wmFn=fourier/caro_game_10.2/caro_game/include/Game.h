#ifndef GAME_H
#define GAME_H

#include "Player.h"
#include "Rules.h"
#include <vector>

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
    Player player1_;
    Player player2_;
    Rules rules_;
    std::vector<int> board_;
};

#endif // GAME_H