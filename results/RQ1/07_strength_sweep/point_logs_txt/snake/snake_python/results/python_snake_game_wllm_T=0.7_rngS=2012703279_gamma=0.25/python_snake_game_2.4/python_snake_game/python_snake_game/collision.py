"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check various types of collisions
    including wall collisions, self-collisions, and food collisions.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_size: Dimensions of the game grid as (width, height)
        """
        self._grid_size = grid_size

    def check_wall_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a position collides with the game boundaries.
        
        Args:
            position: Position to check as (x, y)
            
        Returns:
            True if position is outside the grid boundaries, False otherwise
        """
        x, y = position
        width, height = self._grid_size
        
        return x < 0 or x >= width or y < 0 or y >= height

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if snake collides with itself, False otherwise
        """
        head = snake.head
        return snake.check_collision(head, exclude_tail=True)

    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The snake object to check
            food: The food object to check
            
        Returns:
            True if snake head touches food, False otherwise
        """
        return snake.head == food.position