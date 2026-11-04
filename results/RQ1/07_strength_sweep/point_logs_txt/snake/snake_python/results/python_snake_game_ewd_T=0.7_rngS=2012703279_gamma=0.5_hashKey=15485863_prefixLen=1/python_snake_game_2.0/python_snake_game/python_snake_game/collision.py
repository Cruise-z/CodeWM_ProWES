"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    such as snake-food, snake-boundary, and snake-self collisions.
    """
    
    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check
            food: The Food object to check
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        return snake.head == food.position
    
    @staticmethod
    def check_boundary_collision(snake: Snake, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check
            boundaries: A tuple (width, height) representing game boundaries
            
        Returns:
            True if collision with boundaries occurred, False otherwise
        """
        return snake.check_collision(boundaries)
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        return snake.check_self_collision()