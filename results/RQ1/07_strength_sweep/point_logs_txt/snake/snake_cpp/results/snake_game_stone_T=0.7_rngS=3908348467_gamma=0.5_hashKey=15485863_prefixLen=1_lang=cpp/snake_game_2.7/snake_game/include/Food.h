#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food entity in the game.
 * 
 * Food appears on the game map and can be consumed by the snake.
 * When consumed, it triggers snake growth and updates the score.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance with default properties.
     * 
     * Initializes the food with a default position.
     */
    Food();

    /**
     * @brief Generates food at a random valid position on the map.
     * 
     * @param map_width Width of the game map.
     * @param map_height Height of the game map.
     */
    void generate(int map_width, int map_height);

    /**
     * @brief Consumes the food, removing it from the game.
     * 
     * This method is called when the snake collides with the food.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return A pair representing the x and y coordinates of the food position.
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Checks if the food is currently active (not consumed).
     * 
     * @return True if the food is active, false otherwise.
     */
    bool isActive() const;

private:
    /// The position of the food as (x, y) coordinates
    std::pair<int, int> position_;
    
    /// Flag indicating whether the food is currently active
    bool active_;
};

#endif // FOOD_H