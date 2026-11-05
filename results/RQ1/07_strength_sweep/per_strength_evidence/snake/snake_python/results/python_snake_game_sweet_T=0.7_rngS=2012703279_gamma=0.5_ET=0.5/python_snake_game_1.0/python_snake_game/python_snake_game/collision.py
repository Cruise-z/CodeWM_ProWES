"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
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
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with itself or the boundaries.
        
        Args:
            snake: The snake object to check collisions for.
            food: The food object to check collisions against.
            
        Returns:
            bool: True if collision occurred, False otherwise.
        """
        # Check if snake head hits the boundary
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return True
            
        # Check if snake head collides with any body segment
        for i, segment in enumerate(snake.segments):
            if i == 0:  # Skip head
                continue
            if segment == snake.head:
                return True
                
        return False
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object.
            food: The food object.
            
        Returns:
            bool: True if snake ate the food, False otherwise.
        """
        return snake.head == food.position