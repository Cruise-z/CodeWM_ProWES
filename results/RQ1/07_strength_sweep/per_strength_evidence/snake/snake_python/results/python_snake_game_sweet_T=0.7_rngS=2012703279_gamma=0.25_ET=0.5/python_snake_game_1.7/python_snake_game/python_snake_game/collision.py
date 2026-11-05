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
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the collision detector with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the wall.
        
        Args:
            snake: The snake object to check for wall collision.
            
        Returns:
            bool: True if collision with wall occurred, False otherwise.
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return True
            
        return False
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check for self collision.
            
        Returns:
            bool: True if collision with self occurred, False otherwise.
        """
        head = snake.head
        segments = snake.segments
        
        # Check if head collides with any body segment
        for segment in segments[1:]:  # Skip the head itself
            if segment == head:
                return True
                
        return False
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object to check for food collision.
            food: The food object to check for collision.
            
        Returns:
            bool: True if collision with food occurred, False otherwise.
        """
        return snake.head == food.position