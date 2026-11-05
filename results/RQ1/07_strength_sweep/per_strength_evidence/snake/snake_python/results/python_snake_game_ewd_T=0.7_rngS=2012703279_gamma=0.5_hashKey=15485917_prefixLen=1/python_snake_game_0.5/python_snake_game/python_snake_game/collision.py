"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-boundary collisions,
    snake-self collisions, and snake-food collisions.
    """

    @staticmethod
    def check_boundary_collision(snake: Snake, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check for boundary collision
            boundaries: The width and height of the game area as (width, height)
            
        Returns:
            True if the snake has collided with the boundaries, False otherwise
        """
        return snake.check_collision(boundaries)

    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check for self collision
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        return snake.check_self_collision()

    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check for food collision
            food: The Food instance to check against
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        if food.is_eaten():
            return False
            
        return snake.head == food.position