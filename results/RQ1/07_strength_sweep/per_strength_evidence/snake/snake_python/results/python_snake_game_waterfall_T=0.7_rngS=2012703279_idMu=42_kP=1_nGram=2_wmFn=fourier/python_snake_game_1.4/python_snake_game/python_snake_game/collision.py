"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game grid parameters.
        
        Args:
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: The size of each grid cell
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
            "none" if no collision occurs
            "self" if snake collides with itself
            "boundary" if snake hits game boundary
            "food" if snake eats food
        """
        # Check collision with self
        if snake.check_collision_with_self():
            return "self"
            
        # Get snake head position
        head_x, head_y = snake.get_head_position()
        
        # Check boundary collision
        if (head_x < 0 or head_x >= self.grid_width * self.segment_size or
            head_y < 0 or head_y >= self.grid_height * self.segment_size):
            return "boundary"
            
        # Check food collision
        food_x, food_y = food.get_position()
        if (head_x == food_x and head_y == food_y):
            return "food"
            
        return "none"