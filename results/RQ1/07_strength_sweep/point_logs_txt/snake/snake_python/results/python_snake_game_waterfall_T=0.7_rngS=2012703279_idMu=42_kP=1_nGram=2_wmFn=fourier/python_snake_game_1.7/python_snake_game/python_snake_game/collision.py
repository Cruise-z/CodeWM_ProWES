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
        Initialize the Collision detector with game grid parameters.
        
        Args:
            grid_width: Number of grid cells horizontally
            grid_height: Number of grid cells vertically
            segment_size: The size of each grid cell in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between snake, food, and boundaries.
        
        Args:
            snake: The Snake object to check collisions for
            food: The Food object to check collisions with
            
        Returns:
            A string indicating the type of collision:
            - "none": No collision occurred
            - "food": Snake ate the food
            - "wall": Snake hit a wall
            - "self": Snake collided with itself
        """
        # Check if snake head hits a wall
        head_x, head_y = snake.get_head_position()
        
        # Check horizontal boundaries
        if head_x < 0 or head_x >= self.grid_width * self.segment_size:
            return "wall"
            
        # Check vertical boundaries
        if head_y < 0 or head_y >= self.grid_height * self.segment_size:
            return "wall"
            
        # Check if snake collides with itself
        if snake.check_collision_with_self():
            return "self"
            
        # Check if snake eats food
        if snake.get_head_position() == food.get_position():
            return "food"
            
        # No collision
        return "none"