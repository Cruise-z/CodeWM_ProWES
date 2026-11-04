"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-wall collisions,
    snake-self collisions, and snake-food collisions.
    """

    @staticmethod
    def check_wall_collision(snake: Snake, bounds: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check for collision
            bounds: A tuple (width, height) representing the game area dimensions
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        return snake.check_collision(bounds)

    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check for collision
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # This is already handled in snake.check_collision, but keeping this method
        # for consistency with the interface and potential future expansion
        return snake.check_collision((0, 0))  # Dummy bounds since we're only checking self collision

    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check for collision
            food: The Food instance to check for collision
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        if not food.generated:
            return False
            
        return snake.head == food.position