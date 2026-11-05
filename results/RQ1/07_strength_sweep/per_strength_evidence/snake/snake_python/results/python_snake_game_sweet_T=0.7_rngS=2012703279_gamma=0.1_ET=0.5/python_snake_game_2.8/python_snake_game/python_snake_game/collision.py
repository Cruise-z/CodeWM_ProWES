"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection logic for the snake game."""

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_size: A tuple (width, height) representing the game grid dimensions.
                       Defaults to a 20x20 grid.
        """
        self._grid_width, self._grid_height = grid_size

    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for.
            food: The Food instance to check collision with.
            
        Returns:
            bool: True if the snake's head collides with the food, False otherwise.
        """
        return snake.head == food.position

    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check collision for.
            
        Returns:
            bool: True if the snake's head is outside the grid boundaries, False otherwise.
        """
        head_x, head_y = snake.head
        
        # Check if head is outside grid boundaries
        return (
            head_x < 0 or 
            head_x >= self._grid_width or 
            head_y < 0 or 
            head_y >= self._grid_height
        )

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check collision for.
            
        Returns:
            bool: True if the snake's head collides with any part of its body, False otherwise.
        """
        head = snake.head
        # Check if head position matches any body segment (excluding the head itself)
        for segment in list(snake.body)[1:]:
            if head == segment:
                return True
        return False