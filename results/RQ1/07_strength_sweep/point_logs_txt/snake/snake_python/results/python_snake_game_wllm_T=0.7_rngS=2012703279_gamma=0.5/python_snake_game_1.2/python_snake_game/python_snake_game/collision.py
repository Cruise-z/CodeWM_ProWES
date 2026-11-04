"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the snake game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_width: int, grid_height: int) -> str:
        """
        Check for collisions in the game.
        
        Args:
            snake: The Snake instance to check collisions for.
            food: The Food instance to check collisions with.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            String indicating the type of collision:
            - "none": No collision occurred
            - "wall": Snake hit a wall
            - "self": Snake collided with itself
            - "food": Snake ate food
        """
        # Get snake head position
        head = snake.head
        
        # Check wall collision
        if (head[0] < 0 or head[0] >= grid_width or 
            head[1] < 0 or head[1] >= grid_height):
            return "wall"
            
        # Check self collision
        if snake.check_self_collision():
            return "self"
            
        # Check food collision
        if head == food.position:
            return "food"
            
        # No collision
        return "none"