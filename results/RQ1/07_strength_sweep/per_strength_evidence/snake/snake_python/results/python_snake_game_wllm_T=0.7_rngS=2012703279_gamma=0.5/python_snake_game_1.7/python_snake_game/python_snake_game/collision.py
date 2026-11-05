"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection logic for the game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between the snake and various game elements.
        
        Args:
            snake: The snake instance to check collisions for.
            food: The food instance to check collisions with.
            
        Returns:
            A string indicating the type of collision:
            - "none": No collision occurred
            - "self": Snake collided with itself
            - "boundary": Snake collided with game boundary
            - "food": Snake ate food
        """
        # Check if snake collided with itself
        if snake.check_collision_with_self():
            return "self"
        
        # Get snake head position
        head_position = snake.get_head_position()
        
        # Check if snake hit the boundary
        head_x, head_y = head_position
        if (head_x < 0 or head_x >= self.grid_width or 
            head_y < 0 or head_y >= self.grid_height):
            return "boundary"
        
        # Check if snake ate food
        if head_position == food.get_position():
            return "food"
        
        # No collision occurred
        return "none"