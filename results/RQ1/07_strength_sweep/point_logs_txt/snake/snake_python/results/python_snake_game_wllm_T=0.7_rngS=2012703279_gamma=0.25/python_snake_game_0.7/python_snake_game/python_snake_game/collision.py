"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and food, as well as snake self-collision.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_width: int = 20, grid_height: int = 15) -> bool:
        """
        Check if the snake has collided with the food or itself.
        
        Args:
            snake: The Snake object to check collisions for.
            food: The Food object to check collisions against.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            bool: True if collision occurred, False otherwise.
        """
        # Check if snake head hits food
        if snake.head == food.position:
            return True
            
        # Check if snake head hits itself
        if snake.head in snake.segments[1:]:
            return True
            
        # Check if snake head hits walls
        head_x, head_y = snake.head
        if head_x < 0 or head_x >= grid_width or head_y < 0 or head_y >= grid_height:
            return True
            
        return False