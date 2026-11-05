"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    including wall collisions, self-collisions, and food collisions.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        
    def check_wall_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with the game boundaries.
        
        Args:
            position: A tuple representing the x and y coordinates to check.
            
        Returns:
            True if the position is outside the game grid boundaries, False otherwise.
        """
        x, y = position
        return x < 0 or x >= self._grid_width or y < 0 or y >= self._grid_height
        
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check for self-collision.
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        return snake.is_self_colliding()
        
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check for collision.
            food: The Food object to check for collision.
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise.
        """
        snake_head = snake.get_position()
        food_position = food.get_position()
        return snake_head == food_position