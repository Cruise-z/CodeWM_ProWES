"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    Provides methods to check collisions between the snake's head and various
    game elements like food, boundaries, and itself.
    """

    def __init__(self, grid_width: int = 50, grid_height: int = 50):
        """
        Initialize collision detector with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height

    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between snake and game elements.
        
        Args:
            snake: The Snake instance to check collisions for
            food: The Food instance to check collisions with
            
        Returns:
            String indicating collision type:
            - "NONE" if no collision
            - "SELF" if snake collides with itself
            - "WALL" if snake hits boundary
            - "FOOD" if snake eats food
        """
        # Get snake head position
        head = snake.head
        
        # Check if snake hits wall
        if (head[0] < 0 or head[0] >= self._grid_width or 
            head[1] < 0 or head[1] >= self._grid_height):
            return "WALL"
        
        # Check if snake collides with itself
        if head in snake.segments[1:]:
            return "SELF"
        
        # Check if snake eats food
        if not food.is_eaten and head == food.position:
            return "FOOD"
        
        # No collision
        return "NONE"