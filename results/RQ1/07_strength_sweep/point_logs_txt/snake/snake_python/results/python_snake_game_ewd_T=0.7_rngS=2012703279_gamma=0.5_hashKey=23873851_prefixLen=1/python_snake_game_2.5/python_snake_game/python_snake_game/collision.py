"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check if collisions occur between
    the snake and food, or between the snake and the game boundaries.
    """

    @staticmethod
    def check_collision_with_food(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The Snake object to check for collision.
            food: The Food object to check for collision.
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise.
        """
        return snake.head == food.position

    @staticmethod
    def check_collision_with_boundaries(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake's head collides with the game boundaries.
        
        Args:
            snake: The Snake object to check for collision.
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
            
        Returns:
            True if the snake's head is outside the grid boundaries, False otherwise.
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)

    @staticmethod
    def check_collision_with_self(snake: Snake) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake: The Snake object to check for collision.
            
        Returns:
            True if the snake's head collides with any part of its body, False otherwise.
        """
        # Get the snake's head position
        head = snake.head
        
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake.body[1:]:
            if head == segment:
                return True
                
        return False