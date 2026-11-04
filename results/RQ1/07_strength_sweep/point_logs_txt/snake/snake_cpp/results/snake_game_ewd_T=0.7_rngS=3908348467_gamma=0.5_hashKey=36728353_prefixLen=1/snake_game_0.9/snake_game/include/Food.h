#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food entity in the game.
 * 
 * Food appears at random locations on the game map and can be consumed by the snake.
 * When consumed, it triggers the snake to grow and generates new food at a different location.
 */
class Food {
public:
    /**
     * @brief Default constructor for Food.
     */
    Food();

    /**
     * @brief Generates food at a specified position.
     * 
     * @param position The (x, y) coordinates where food should be generated.
     */
    void generate(std::pair<int, int> position);

    /**
     * @brief Consumes the food, which typically triggers snake growth.
     * 
     * @return True if food was successfully consumed, false otherwise.
     */
    bool consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return The (x, y) coordinates of the food.
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Checks if food is currently present on the map.
     * 
     * @return True if food exists, false otherwise.
     */
    bool isPresent() const;

private:
    /**
     * @brief The current position of the food on the game map.
     */
    std::pair<int, int> position_;

    /**
     * @brief Flag indicating whether food is currently present.
     */
    bool present_;
};

#endif // FOOD_H