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
    Handles collision detection in the game.
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the Collision handler with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height

    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions in the game.
        
        Args:
            snake: The snake object to check collisions for.
            food: The food object to check collisions with.
            
        Returns:
            String indicating the type of collision:
            - "none": No collision occurred
            - "wall": Snake hit the wall
            - "self": Snake collided with itself
            - "food": Snake ate the food
        """
        # Check if snake head hits the wall
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return "wall"
        
        # Check if snake collides with itself
        if snake.head in snake.segments[1:]:
            return "self"
        
        # Check if snake eats food
        if snake.head == food.position:
            return "food"
        
        # No collision occurred
        return "none"