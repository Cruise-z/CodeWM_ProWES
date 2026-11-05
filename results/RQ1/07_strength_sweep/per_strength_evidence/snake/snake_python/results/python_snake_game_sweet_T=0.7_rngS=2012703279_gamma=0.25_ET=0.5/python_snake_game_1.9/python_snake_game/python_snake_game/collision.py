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
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> Tuple[bool, bool]:
        """
        Check for collisions between the snake and food, and boundaries.
        
        Args:
            snake: The Snake instance to check collisions for.
            food: The Food instance to check collisions with.
            
        Returns:
            Tuple of (snake_collided, boundary_collided) where:
            - snake_collided: True if snake collided with itself or food.
            - boundary_collided: True if snake went out of bounds.
        """
        # Check if snake head hits the boundary
        head_x, head_y = snake.head
        boundary_collided = (
            head_x < 0 or 
            head_x >= self._grid_width or 
            head_y < 0 or 
            head_y >= self._grid_height
        )
        
        # Check if snake collides with itself
        snake_collided = snake.check_self_collision()
        
        # Check if snake eats food
        if not snake_collided and not boundary_collided:
            snake_collided = food.check_eaten(snake.head)
        
        return (snake_collided, boundary_collided)