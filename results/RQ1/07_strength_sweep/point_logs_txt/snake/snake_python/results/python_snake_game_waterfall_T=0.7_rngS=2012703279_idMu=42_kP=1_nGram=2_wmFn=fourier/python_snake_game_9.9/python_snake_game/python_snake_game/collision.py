"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles checking for
collisions between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check if the snake has collided with
    itself, the boundaries, or has eaten food.
    """
    
    def __init__(self, grid_width: int, grid_height: int) -> None:
        """
        Initialize the Collision detector with grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has hit any wall boundary.
        
        Args:
            snake: The Snake object to check for collisions
            
        Returns:
            True if the snake has hit a wall boundary, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head position is outside the grid boundaries
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return True
            
        return False
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check for collisions
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        head = snake.head
        segments = snake.segments
        
        # Check if the head position matches any segment position (excluding head)
        for i, segment in enumerate(segments):
            if segment == head and i != 0:  # Skip checking head against itself
                return True
                
        return False
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake object to check for collisions
            food: The Food object to check for collisions
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake.head == food.position