"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the snake game."""
    
    def __init__(self, grid_width: int, grid_height: int) -> None:
        """
        Initialize the Collision detector with grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
        """
        self._grid_width: int = grid_width
        self._grid_height: int = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with itself or the boundaries.
        
        Args:
            snake: The Snake object to check collisions for
            food: The Food object to check collisions against
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Get snake head position
        head = snake.head
        
        # Check boundary collision
        if (head[0] < 0 or head[0] >= self._grid_width or 
            head[1] < 0 or head[1] >= self._grid_height):
            return True
        
        # Check self collision
        collision_positions = snake.get_collision_positions()
        if head in collision_positions:
            return True
        
        return False
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake object to check collision for
            food: The Food object to check collision against
            
        Returns:
            True if snake ate the food, False otherwise
        """
        return snake.head == food.position