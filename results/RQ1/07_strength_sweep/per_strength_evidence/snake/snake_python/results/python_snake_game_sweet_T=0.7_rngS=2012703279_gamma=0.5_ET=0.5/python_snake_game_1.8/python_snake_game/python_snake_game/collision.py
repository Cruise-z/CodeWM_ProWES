"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_wall_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has collided with the walls of the game grid.
        
        Args:
            snake: The Snake instance to check.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            True if the snake's head has collided with a wall, False otherwise.
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check.
            
        Returns:
            True if the snake's head has collided with any part of its body, False otherwise.
        """
        head = snake.head
        # Check if head position collides with any body segment (excluding head itself)
        return snake.check_collision(head)
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake instance to check.
            food: The Food instance to check against.
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise.
        """
        return snake.head == food.position