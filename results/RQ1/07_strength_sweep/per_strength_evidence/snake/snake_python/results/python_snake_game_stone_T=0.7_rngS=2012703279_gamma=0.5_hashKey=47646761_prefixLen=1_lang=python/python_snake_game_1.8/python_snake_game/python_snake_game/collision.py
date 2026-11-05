"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    including snake-to-self, snake-to-food, and snake-to-boundaries.
    """
    
    def __init__(self, grid_width: int = 640, grid_height: int = 480, 
                 cell_size: int = 10):
        """
        Initialize collision detector with game grid parameters.
        
        Args:
            grid_width: The width of the game grid in pixels
            grid_height: The height of the game grid in pixels
            cell_size: The size of each grid cell in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
    
    def check_collision_with_self(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check for collisions
            
        Returns:
            True if the snake's head has collided with any of its body segments, False otherwise
        """
        return snake.check_collision_with_self()
    
    def check_collision_with_boundaries(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check for boundary collisions
            
        Returns:
            True if the snake's head is outside the game boundaries, False otherwise
        """
        head = snake.head
        return (head[0] < 0 or head[0] >= self._grid_width or 
                head[1] < 0 or head[1] >= self._grid_height)
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check for food collision
            food: The Food instance to check for collision
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        if food.is_eaten:
            return False
        return snake.head == food.position