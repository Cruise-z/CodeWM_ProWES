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
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for.
            food: The Food instance to check collision with.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            bool: True if collision occurred, False otherwise.
        """
        # Check if snake head collides with food
        if snake.head == food.position:
            return True
            
        # Check if snake collides with itself (head collides with any body segment)
        # Skip the first segment (head) as it would always collide with itself
        for segment in snake.segments[1:]:
            if snake.head == segment:
                return True
                
        # Check if snake hits the boundary
        head_x, head_y = snake.head
        if head_x < 0 or head_x >= grid_width or head_y < 0 or head_y >= grid_height:
            return True
            
        return False