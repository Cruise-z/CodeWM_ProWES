#ifndef GAME_H
#define GAME_H

/**
 * @file Game.h
 * @brief Header file for the Game class.
 * 
 * This file declares the Game class which orchestrates the main game loop
 * and manages interactions between game entities.
 */

/**
 * @class Game
 * @brief Main game class that orchestrates the game lifecycle.
 * 
 * The Game class manages the overall game state, including the ball, paddle,
 * bricks, collision detection, and scoring system. It controls the main game loop
 * and coordinates the interactions between different game components.
 */
class Game {
public:
    /**
     * @brief Construct a new Game object.
     */
    Game();

    /**
     * @brief Run the main game loop.
     * 
     * This method starts the game loop where all game components are updated
     * and rendered. The loop continues until the game ends.
     * 
     * @return int Exit status of the game
     */
    int run();

private:
    // Private member variables can be added here if needed
    // For now, the orchestration is handled through composition
};

#endif // GAME_H