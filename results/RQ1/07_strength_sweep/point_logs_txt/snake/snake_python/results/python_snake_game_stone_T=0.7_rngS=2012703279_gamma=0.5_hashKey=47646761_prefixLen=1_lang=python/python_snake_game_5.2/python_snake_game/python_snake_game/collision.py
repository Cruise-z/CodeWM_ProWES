"""
Collision detection implementation for the snake game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    def __init__(self, grid_size: Tuple[int, int]):
        """
        Initialize the collision detector with game grid size.
        
        Args:
            grid_size: Tuple of (width, height) representing the game grid dimensions
        """
        self._grid_width, self._grid_height = grid_size
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between snake and food, or snake and boundaries.
        
        Args:
            snake: Snake instance to check for collisions
            food: Food instance to check for collisions
            
        Returns:
            String indicating the type of collision:
            - "none" if no collision occurred
            - "food" if snake head collides with food
            - "boundary" if snake head goes out of bounds
            - "self" if snake head collides with its own body
        """
        # Get snake head position
        head = snake.head
        
        # Check boundary collision
        if (head[0] < 0 or head[0] >= self._grid_width or 
            head[1] < 0 or head[1] >= self._grid_height):
            return "boundary"
        
        # Check self collision (head colliding with body)
        if snake.check_collision(head):
            return "self"
        
        # Check food collision
        if head == food.position:
            return "food"
        
        # No collision
        return "none"