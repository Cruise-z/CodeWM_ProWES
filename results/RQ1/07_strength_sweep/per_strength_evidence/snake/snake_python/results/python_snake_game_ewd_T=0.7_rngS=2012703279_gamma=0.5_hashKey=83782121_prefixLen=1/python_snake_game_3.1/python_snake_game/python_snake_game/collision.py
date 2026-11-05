"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    such as snake-self collision, boundary collision, and food collision.
    """

    def __init__(self, grid_width: int = 50, grid_height: int = 50):
        """
        Initialize the collision detector with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height

    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between snake, food, and boundaries.
        
        This method checks for three types of collisions:
        1. Snake collides with itself
        2. Snake collides with boundaries
        3. Snake collides with food
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check collisions with
            
        Returns:
            A string indicating the type of collision:
            - "SELF_COLLISION" if snake collides with itself
            - "BOUNDARY_COLLISION" if snake collides with boundaries
            - "FOOD_COLLISION" if snake eats food
            - "NO_COLLISION" if no collision occurs
        """
        # Check if snake head hits boundaries
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return "BOUNDARY_COLLISION"

        # Check if snake collides with itself (excluding head)
        if snake.head in snake.segments[1:]:
            return "SELF_COLLISION"

        # Check if snake eats food
        if not food.is_eaten and snake.head == food.position:
            return "FOOD_COLLISION"

        return "NO_COLLISION"