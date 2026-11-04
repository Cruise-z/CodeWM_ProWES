#ifndef GAME_H
#define GAME_H

/**
 * @file Game.h
 * @brief Header file for the Game class that orchestrates the Pong game.
 */

/**
 * @class Game
 * @brief Main game class that controls the game loop and coordinates
 *        interactions between game entities.
 */
class Game {
public:
    /**
     * @brief Run the main game loop.
     * 
     * This method initializes the game and enters the main loop where
     * game updates and rendering occur.
     */
    void run();
};

#endif // GAME_H