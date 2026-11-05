"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the collision detector.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between snake, food, and boundaries.
        
        Args:
            snake: The snake object.
            food: The food object.
            
        Returns:
            String indicating the type of collision:
            - "none": No collision occurred
            - "boundary": Snake hit the boundary
            - "self": Snake collided with itself
            - "food": Snake ate the food
        """
        # Check if snake head hits the boundary
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return "boundary"
            
        # Check if snake collides with itself
        if snake.check_collision_with_self():
            return "self"
            
        # Check if snake eats the food
        if snake.head == food.position:
            return "food"
            
        return "none"