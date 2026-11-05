"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries.
    """

    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_width: int, grid_height: int) -> Tuple[bool, bool]:
        """
        Check for collisions in the game.
        
        Args:
            snake: The snake object to check collisions for.
            food: The food object to check collisions with.
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
            
        Returns:
            A tuple containing (snake_collided, food_eaten).
            snake_collided: True if snake collides with itself or boundaries.
            food_eaten: True if snake head touches food position.
        """
        # Check if snake head hits the boundary
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= grid_width or 
            head_y < 0 or head_y >= grid_height):
            return (True, False)
        
        # Check if snake collides with itself
        if snake.check_self_collision():
            return (True, False)
        
        # Check if snake eats the food
        if snake.head == food.position:
            return (False, True)
        
        # No collision
        return (False, False)