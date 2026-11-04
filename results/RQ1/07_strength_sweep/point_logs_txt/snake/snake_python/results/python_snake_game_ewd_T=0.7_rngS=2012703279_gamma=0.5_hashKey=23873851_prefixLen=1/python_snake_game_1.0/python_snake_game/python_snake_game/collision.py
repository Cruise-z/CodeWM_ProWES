"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the snake game."""

    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the collision detector with grid dimensions.
        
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
            - "none": No collision
            - "wall": Snake hit the wall
            - "self": Snake collided with itself
            - "food": Snake ate the food
        """
        # Check if snake hit the wall
        head = snake.head
        if (head[0] < 0 or head[0] >= self._grid_width or 
            head[1] < 0 or head[1] >= self._grid_height):
            return "wall"
        
        # Check if snake collided with itself
        if head in snake.segments[1:]:
            return "self"
        
        # Check if snake ate the food
        if head == food.position:
            return "food"
        
        # No collision
        return "none"