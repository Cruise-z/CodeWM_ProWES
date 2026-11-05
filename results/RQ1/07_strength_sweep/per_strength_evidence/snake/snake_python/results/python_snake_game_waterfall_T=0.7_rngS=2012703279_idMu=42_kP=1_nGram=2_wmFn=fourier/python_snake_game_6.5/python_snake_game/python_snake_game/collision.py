"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    such as snake-self collision, food consumption, and boundary violations.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize a new Collision instance.
        
        Args:
            grid_width: The width of the game grid in cells.
            grid_height: The height of the game grid in cells.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for various collision scenarios.
        
        Args:
            snake: The Snake instance to check collisions for.
            food: The Food instance to check against.
            
        Returns:
            A string describing the collision type:
            - "none": No collision occurred
            - "self": Snake collided with itself
            - "food": Snake ate food
            - "boundary": Snake hit the boundary
        """
        # Check if snake collides with itself
        if snake.collides_with_self():
            return "self"
        
        # Check if snake hits boundary
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return "boundary"
        
        # Check if snake ate food
        if not food.is_eaten and snake.head == food.position:
            return "food"
        
        return "none"