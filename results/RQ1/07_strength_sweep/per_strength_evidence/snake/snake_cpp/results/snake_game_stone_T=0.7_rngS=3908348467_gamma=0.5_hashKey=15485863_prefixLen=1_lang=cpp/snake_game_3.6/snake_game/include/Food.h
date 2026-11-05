#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include <utility>

/**
 * Manages the food entity in the game.
 * Handles food generation and consumption logic.
 */
class Food {
public:
    /**
     * Constructs a new Food instance.
     * Initializes the food with a default position.
     */
    Food();

    /**
     * Generates food at a random position within the given map dimensions.
     * @param width The width of the game map
     * @param height The height of the game map
     */
    void generate(int width, int height);

    /**
     * Consumes the food, removing it from the game.
     * This method is typically called when the snake eats the food.
     */
    void consume();

    /**
     * Gets the current position of the food.
     * @return The position of the food as a Point
     */
    Point getPosition() const;

    /**
     * Sets the position of the food.
     * @param position The new position for the food
     */
    void setPosition(const Point& position);

    /**
     * Checks if the food is currently consumed.
     * @return true if the food has been consumed, false otherwise
     */
    bool isConsumed() const;

private:
    /**
     * The position of the food on the game grid.
     */
    Point position_;

    /**
     * Flag indicating whether the food has been consumed.
     */
    bool consumed_;
};

#endif // FOOD_H