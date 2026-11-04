"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic for the snake game including wall collisions,
self-collisions, and food collisions.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the snake game."""
    
    def __init__(self, grid_width: int, grid_height: int) -> None:
        """
        Initialize the Collision handler with grid dimensions.
        
        Args:
            grid_width: The width of the game grid
            grid_height: The height of the game grid
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the wall.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        x, y = head_position
        return (x < 0 or x >= self._grid_width or 
                y < 0 or y >= self._grid_height)
    
    def check_self_collision(self, head_position: Tuple[int, int], 
                           snake_body: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            snake_body: List of (x, y) tuples representing snake body segments
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Skip the first element (head) when checking for self-collision
        for segment in snake_body[1:]:
            if segment == head_position:
                return True
        return False
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with food.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return head_position == food_position