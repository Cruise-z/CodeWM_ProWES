"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the snake game."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the collision detector with game grid dimensions.
        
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
            snake: The snake object.
            food: The food object.
            
        Returns:
            String indicating the type of collision:
            - "none": No collision
            - "wall": Snake hit the wall
            - "self": Snake collided with itself
            - "food": Snake ate the food
        """
        # Check if snake head hits the wall
        head = snake.head
        if (head[0] < 0 or head[0] >= self._grid_width or 
            head[1] < 0 or head[1] >= self._grid_height):
            return "wall"
            
        # Check if snake collides with itself
        if snake.check_self_collision():
            return "self"
            
        # Check if snake eats food
        if food.check_eaten(snake.head):
            return "food"
            
        return "none"