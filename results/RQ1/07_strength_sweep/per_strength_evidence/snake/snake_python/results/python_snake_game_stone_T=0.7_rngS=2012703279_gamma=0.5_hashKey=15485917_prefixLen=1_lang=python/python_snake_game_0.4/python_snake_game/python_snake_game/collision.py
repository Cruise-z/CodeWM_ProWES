"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions
    and snake-boundary collisions.
    """
    
    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            
        Returns:
            True if the snake's head collides with the food, False otherwise
        """
        if food.is_eaten():
            return False
            
        return snake.head == food.position
    
    @staticmethod
    def check_snake_boundary_collision(snake: Snake, screen_width: int, 
                                       screen_height: int) -> bool:
        """
        Check if the snake's head collides with the game boundaries.
        
        Args:
            snake: The Snake instance to check
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            
        Returns:
            True if the snake's head is out of bounds, False otherwise
        """
        return snake.is_out_of_bounds(screen_width, screen_height)
    
    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake: The Snake instance to check
            
        Returns:
            True if the snake collides with itself, False otherwise
        """
        # Check if the head collides with any part of the body (excluding the head)
        head = snake.head
        segments = snake.segments[1:]  # Exclude head from collision check
        
        return head in segments