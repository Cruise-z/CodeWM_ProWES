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
    such as snake-self collision, food collision, and boundary collision.
    """

    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check for self-collision.
            
        Returns:
            True if the snake has collided with itself, False otherwise.
        """
        # Get the snake's head position
        head = snake.head
        
        # Check if the head position matches any body segment (excluding the head itself)
        for segment in snake.body[1:]:
            if segment == head:
                return True
                
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check for food collision.
            food: The Food object to check for collision.
            
        Returns:
            True if the snake's head has collided with the food, False otherwise.
        """
        return snake.head == food.position
    
    @staticmethod
    def check_boundary_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check for boundary collision.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            True if the snake has collided with a boundary, False otherwise.
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        if head_x < 0 or head_x >= grid_width or head_y < 0 or head_y >= grid_height:
            return True
            
        return False