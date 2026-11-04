"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the snake game."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The snake object to check collision for.
            food: The food object to check collision with.
            
        Returns:
            True if the snake's head collides with the food, False otherwise.
        """
        return snake.head == food.position
    
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundary.
        
        Args:
            snake: The snake object to check collision for.
            
        Returns:
            True if the snake's head is outside the grid boundaries, False otherwise.
        """
        head_x, head_y = snake.head
        
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check collision for.
            
        Returns:
            True if the snake's head collides with any of its body segments, False otherwise.
        """
        head = snake.head
        segments = snake.segments
        
        # Check if head collides with any segment except the head itself
        for i, segment in enumerate(segments):
            if i == 0:  # Skip the head
                continue
            if head == segment:
                return True
                
        return False