"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with game grid properties.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between the snake and food or boundaries.
        
        Args:
            snake: The Snake object to check collisions for
            food: The Food object to check collisions against
            
        Returns:
            "food" if snake ate food
            "boundary" if snake hit boundary
            "self" if snake collided with itself
            "none" if no collision occurred
        """
        # Get snake head position
        head_x, head_y = snake.get_head_position()
        
        # Check boundary collision
        if (head_x < 0 or head_x >= self.grid_width * self.segment_size or
            head_y < 0 or head_y >= self.grid_height * self.segment_size):
            return "boundary"
        
        # Check self collision
        if snake.check_collision_with_self():
            return "self"
        
        # Check food collision
        food_x, food_y = food.get_position()
        if (head_x == food_x and head_y == food_y):
            return "food"
        
        return "none"