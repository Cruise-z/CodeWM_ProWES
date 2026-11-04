"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection logic for the game."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake instance to check.
            food: The Food instance to check.
            
        Returns:
            bool: True if collision occurred, False otherwise.
        """
        return snake.head == food.position
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check.
            
        Returns:
            bool: True if self-collision occurred, False otherwise.
        """
        # Check if the head collides with any segment of the body
        head = snake.head
        segments = snake.segments[1:]  # Exclude head from body segments
        
        return head in segments
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the wall.
        
        Args:
            snake: The Snake instance to check.
            
        Returns:
            bool: True if wall collision occurred, False otherwise.
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)