#ifndef GAME_H
#define GAME_H

/**
 * @file Game.h
 * @brief Header file for the Game class that orchestrates the Pong game.
 * 
 * This file declares the Game class which controls the overall game flow,
 * including initialization, game loop execution, and cleanup.
 */

/**
 * @class Game
 * @brief Main game class that orchestrates all game components.
 * 
 * The Game class manages the lifecycle of the Pong game, coordinating
 * between the Ball, Paddle, Brick, Collision, and Score components.
 */
class Game {
public:
    /**
     * @brief Run the main game loop.
     * 
     * This method initializes the game components and executes the main
     * game loop until the game ends.
     * 
     * @return int Exit status of the game execution
     */
    int run();
};

#endif // GAME_H