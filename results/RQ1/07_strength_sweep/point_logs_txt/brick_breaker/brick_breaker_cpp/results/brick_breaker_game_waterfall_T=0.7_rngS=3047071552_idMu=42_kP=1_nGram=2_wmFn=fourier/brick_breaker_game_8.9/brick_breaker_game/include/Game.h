/*
 * Game.h
 *
 * Header file for the Game class which orchestrates the Pong game.
 * This class manages the game loop and coordinates between game components.
 */

#ifndef GAME_H
#define GAME_H

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

/**
 * @brief Main game class that orchestrates the Pong game.
 *
 * The Game class controls the game loop and manages interactions
 * between the ball, paddle, bricks, collision detection, and scoring system.
 */
class Game {
private:
    Ball ball;           ///< The game ball
    Paddle paddle;       ///< The player's paddle
    Brick bricks[10];    ///< Array of bricks to be broken
    Collision collision; ///< Collision detection logic
    Score score;         ///< Current game score

public:
    /**
     * @brief Construct a new Game object
     */
    Game();

    /**
     * @brief Run the main game loop
     *
     * This method starts the game loop where all game components are updated
     * and rendered. The loop continues until the game ends.
     */
    void run();
};

#endif // GAME_H