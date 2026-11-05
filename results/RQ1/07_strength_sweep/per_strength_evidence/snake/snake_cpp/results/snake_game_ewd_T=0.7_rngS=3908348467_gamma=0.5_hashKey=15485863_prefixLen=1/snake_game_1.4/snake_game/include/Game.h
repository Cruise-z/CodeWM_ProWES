#ifndef GAME_H
#define GAME_H

class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Orchestrates the game logic by coordinating Snake, Food, Map, and Rules components.
 */
class Game {
public:
    /**
     * @brief Constructs a new Game instance.
     */
    Game();

    /**
     * @brief Runs the main game loop.
     */
    void run();

private:
    Snake& snake_;
    Food& food_;
    Map& map_;
    Rules& rules_;
};

#endif // GAME_H