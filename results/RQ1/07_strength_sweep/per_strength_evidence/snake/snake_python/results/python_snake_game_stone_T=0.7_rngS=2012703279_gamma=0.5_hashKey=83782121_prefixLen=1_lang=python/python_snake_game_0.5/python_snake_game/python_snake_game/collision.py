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
            True if snake head and food positions match, False otherwise
        """
        return snake.head == food.get_position()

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
            True if self-collision occurred, False otherwise
        """
        # We can reuse the existing method from Snake class
        # But we need to pass appropriate boundaries (this is a bit of a hack)
        # For now, we'll just call the snake's method directly
        # A better approach would be to modify the snake's method to accept
        # a parameter indicating whether to check self-collision
        # However, sticking to the design constraints, we'll use the existing method
        # and assume the boundaries are large enough to not interfere
        # In practice, this might need refactoring
        return snake.check_collision((10000, 10000))  # Large boundaries to avoid boundary check