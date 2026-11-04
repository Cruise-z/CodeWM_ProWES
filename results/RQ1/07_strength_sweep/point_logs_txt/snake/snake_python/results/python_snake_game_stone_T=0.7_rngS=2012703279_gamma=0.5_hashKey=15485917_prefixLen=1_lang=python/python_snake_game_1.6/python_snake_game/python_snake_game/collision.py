"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries.
    """

    @staticmethod
    def check_collision(snake: Snake, food: Food, bounds: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision with
            bounds: A tuple representing the width and height of the game area
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Check if snake head touches food
        if snake.head == food.position:
            return True
            
        # Check if snake collides with itself or boundaries
        return snake.check_collision(bounds)

    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if collision occurred, False otherwise
        """
        # This method is redundant since snake.check_collision already handles self collision
        # but keeping it for explicit interface compliance
        return snake.check_collision((0, 0))  # Bounds not needed for self collision check

    @staticmethod
    def check_boundaries_collision(snake: Snake, bounds: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with game boundaries.
        
        Args:
            snake: The Snake instance to check collision for
            bounds: A tuple representing the width and height of the game area
            
        Returns:
            True if collision occurred, False otherwise
        """
        # This method is redundant since snake.check_collision already handles boundary checks
        # but keeping it for explicit interface compliance
        return snake.check_collision(bounds)