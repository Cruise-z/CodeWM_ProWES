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

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the Collision handler with grid dimensions.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between the snake and game elements.
        
        Args:
            snake: The snake object to check collisions for.
            food: The food object to check collisions with.
            
        Returns:
            A string indicating the type of collision:
            - "none": No collision occurred
            - "self": Snake collided with itself
            - "boundary": Snake collided with game boundary
            - "food": Snake ate the food
        """
        # Check collision with self
        if snake.check_collision_with_self():
            return "self"
        
        # Check collision with boundaries
        head = snake.head
        if (head[0] < 0 or head[0] >= self._grid_width or 
            head[1] < 0 or head[1] >= self._grid_height):
            return "boundary"
        
        # Check collision with food
        if head == food.position:
            return "food"
        
        return "none"