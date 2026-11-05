"""
Collision detection module for the Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    including wall collisions, self-collisions, and food collisions.
    """
    
    def __init__(self, grid_width: int, grid_height: int) -> None:
        """
        Initialize the Collision handler with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_wall_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with the game boundaries.
        
        Args:
            position: The (x, y) position to check
            
        Returns:
            True if the position is outside the grid boundaries, False otherwise
        """
        x, y = position
        return (x < 0 or x >= self._grid_width or 
                y < 0 or y >= self._grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if the snake's head collides with any body segment, False otherwise
        """
        return snake.collides_with_self()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The Snake object
            food: The Food object
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        if not food.is_generated():
            return False
            
        return snake.head == food.position