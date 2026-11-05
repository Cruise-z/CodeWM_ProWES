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
    that can occur during gameplay, such as snake-boundary collisions
    and snake-food collisions.
    """

    @staticmethod
    def check_boundary_collision(snake: Snake, bounds: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check
            bounds: The game area dimensions (width, height)
            
        Returns:
            True if collision with boundaries occurred, False otherwise
        """
        return snake.check_collision(bounds)

    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        return snake.head == food.position

    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check
            
        Returns:
            True if self-collision occurred, False otherwise
        """
        # Check if head collides with any body segment
        head = snake.head
        segments = snake.segments[1:]  # Skip head segment
        
        return head in segments