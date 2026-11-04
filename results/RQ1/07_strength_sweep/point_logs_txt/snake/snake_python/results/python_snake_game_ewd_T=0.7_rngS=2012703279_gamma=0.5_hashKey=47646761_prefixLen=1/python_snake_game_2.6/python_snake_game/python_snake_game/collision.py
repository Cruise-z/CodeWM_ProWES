"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_wall_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has collided with the game boundary walls.
        
        Args:
            snake: The Snake object to check for collisions.
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            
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
            snake: The Snake object to check for collisions.
            
        Returns:
            True if the snake's head has collided with any part of its body,
            False otherwise.
        """
        head = snake.head
        segments = snake.segments
        
        # Check if head collides with any body segment (excluding the head itself)
        return head in segments[1:]
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake object to check for collisions.
            food: The Food object to check for collisions.
            
        Returns:
            True if the snake's head has collided with the food, False otherwise.
        """
        return snake.head == food.position