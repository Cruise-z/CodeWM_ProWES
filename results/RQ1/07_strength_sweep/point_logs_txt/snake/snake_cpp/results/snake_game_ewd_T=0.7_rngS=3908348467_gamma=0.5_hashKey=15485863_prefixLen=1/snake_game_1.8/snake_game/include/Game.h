#ifndef GAME_H
#define GAME_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <memory>

class Game {
public:
    /**
     * Constructs a new Game instance.
     * Initializes all game components with default settings.
     */
    Game();

    /**
     * Runs the main game loop.
     * This method orchestrates the game flow by calling the necessary
     * methods on the game components in the correct order.
     */
    void run();

private:
    /**
     * Updates the game state based on current conditions.
     * Checks for collisions, food consumption, and updates game rules.
     */
    void updateGameState();

    /**
     * Draws the current game state to the screen.
     * Renders the map, snake, and food in their current positions.
     */
    void draw();

    /**
     * Checks if the game has ended.
     * Returns true if the game should stop running.
     */
    bool isGameOver() const;

    // Game components
    Snake snake_;
    Food food_;
    Map map_;
    Rules rules_;

    // Game state
    bool game_over_;
    int score_;
};

#endif // GAME_H