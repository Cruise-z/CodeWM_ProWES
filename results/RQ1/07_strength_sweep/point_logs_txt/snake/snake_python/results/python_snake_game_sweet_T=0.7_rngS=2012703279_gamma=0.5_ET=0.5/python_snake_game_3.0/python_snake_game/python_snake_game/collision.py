"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_width: int = 20, 
                       grid_height: int = 15) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake instance to check collisions for.
            food: The Food instance to check collisions against.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            bool: True if collision occurred, False otherwise.
        """
        # Check if snake head collides with food
        if snake.head == food.position:
            return True
            
        # Check if snake head collides with itself (body)
        if snake.head in snake.segments[1:]:
            return True
            
        # Check if snake head goes out of bounds
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= grid_width or 
            head_y < 0 or head_y >= grid_height):
            return True
            
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The Snake instance to check collisions for.
            food: The Food instance to check collisions against.
            
        Returns:
            bool: True if snake head collides with food, False otherwise.
        """
        return snake.head == food.position
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake's head collides with its own body.
        
        Args:
            snake: The Snake instance to check collisions for.
            
        Returns:
            bool: True if snake head collides with body, False otherwise.
        """
        return snake.head in snake.segments[1:]
    
    @staticmethod
    def check_bounds_collision(snake: Snake, grid_width: int = 20, 
                              grid_height: int = 15) -> bool:
        """
        Check if the snake's head goes out of the game grid bounds.
        
        Args:
            snake: The Snake instance to check collisions for.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            bool: True if snake head is out of bounds, False otherwise.
        """
        head_x, head_y = snake.head
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)