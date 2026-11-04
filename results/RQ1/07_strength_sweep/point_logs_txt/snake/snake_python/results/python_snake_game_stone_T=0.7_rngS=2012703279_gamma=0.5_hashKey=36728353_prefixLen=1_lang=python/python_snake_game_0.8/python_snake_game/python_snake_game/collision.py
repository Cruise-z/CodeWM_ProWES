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
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_wall_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check
            grid_width: Width of the game grid
            grid_height: Height of the game grid
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = snake.head
        return (
            head_x < 0 or 
            head_x >= grid_width or 
            head_y < 0 or 
            head_y >= grid_height
        )
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        head = snake.head
        # Skip the head comparison as it's always equal to itself
        for segment in snake.body[1:]:
            if segment == head:
                return True
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return snake.head == food.position