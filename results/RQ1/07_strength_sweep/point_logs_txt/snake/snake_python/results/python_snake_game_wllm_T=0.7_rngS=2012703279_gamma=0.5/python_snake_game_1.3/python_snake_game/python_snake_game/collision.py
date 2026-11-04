"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize collision detector with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The snake object to check collision for.
            food: The food object to check collision with.
            
        Returns:
            True if snake head collides with food, False otherwise.
        """
        return snake.head == food.position
        
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake's head collides with the game boundary.
        
        Args:
            snake: The snake object to check collision for.
            
        Returns:
            True if snake head collides with boundary, False otherwise.
        """
        head_x, head_y = snake.head
        
        # Check if head position is outside the grid boundaries
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)
        
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake: The snake object to check collision for.
            
        Returns:
            True if snake collides with itself, False otherwise.
        """
        return snake.check_self_collision()