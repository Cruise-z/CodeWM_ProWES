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
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions
    and snake-boundary/self-collisions.
    """

    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision against
            
        Returns:
            True if snake head and food occupy the same position, False otherwise
        """
        if not food.is_generated():
            return False
            
        return snake.head == food.position

    @staticmethod
    def check_snake_boundary_collision(snake: Snake, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check collision for
            boundaries: The (width, height) of the game area
            
        Returns:
            True if collision with boundaries occurred, False otherwise
        """
        return snake.check_collision(boundaries)

    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if snake collides with itself, False otherwise
        """
        # We already have this functionality in snake.check_collision
        # But for clarity and consistency with the interface, we'll provide
        # a dedicated method here that takes only snake as parameter
        # Note: This assumes the boundaries are handled elsewhere
        # For simplicity, we'll just delegate to snake's method
        # In a more complex system, we might want to pass boundaries here too
        # But since the design shows collision.py as pure rule, we'll keep it simple
        return snake.check_collision((1000, 1000))  # Arbitrary large values to avoid boundary check