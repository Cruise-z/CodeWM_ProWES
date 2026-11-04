"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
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
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The snake object to check collisions for.
            food: The food object to check collisions against.
            
        Returns:
            bool: True if collision occurred, False otherwise.
        """
        # Check if snake head touches food
        return snake.head == food.position
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundary.
        
        Args:
            snake: The snake object to check collisions for.
            
        Returns:
            bool: True if wall collision occurred, False otherwise.
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check collisions for.
            
        Returns:
            bool: True if self collision occurred, False otherwise.
        """
        # Check if the snake head collides with any of its body segments
        head = snake.head
        segments = snake.segments
        
        # Skip the head when checking for collisions with body
        body_segments = segments[1:]
        
        return head in body_segments