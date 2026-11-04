#ifndef GAME_H
#define GAME_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

class Game {
public:
    /**
     * Constructs a new Game instance.
     * Initializes the game components with default settings.
     */
    Game();

    /**
     * Runs the main game loop.
     * This method orchestrates the game flow by calling the necessary
     * methods on the game components in the correct sequence.
     */
    void run();

private:
    Snake snake_;
    Food food_;
    Map map_;
    Rules rules_;
};

#endif // GAME_H