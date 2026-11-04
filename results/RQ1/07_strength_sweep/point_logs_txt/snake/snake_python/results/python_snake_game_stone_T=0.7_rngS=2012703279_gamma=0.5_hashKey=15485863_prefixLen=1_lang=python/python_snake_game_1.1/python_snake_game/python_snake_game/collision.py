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
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_collision_with_food(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check.
            food: The Food object to check against.
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise.
        """
        return snake.head == food.position
    
    @staticmethod
    def check_collision_with_self(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check.
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        return snake.check_collision_with_self()
    
    @staticmethod
    def check_collision_with_bounds(snake: Snake, width: int, height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check.
            width: The width of the game area.
            height: The height of the game area.
            
        Returns:
            True if the snake's head is outside the game boundaries,
            False otherwise.
        """
        return snake.check_collision_with_bounds(width, height)
    
    @staticmethod
    def check_all_collisions(snake: Snake, food: Food, width: int, height: int) -> bool:
        """
        Check all possible collisions for the current game state.
        
        Args:
            snake: The Snake object to check.
            food: The Food object to check against.
            width: The width of the game area.
            height: The height of the game area.
            
        Returns:
            True if any collision occurred, False otherwise.
        """
        return (
            Collision.check_collision_with_self(snake) or
            Collision.check_collision_with_bounds(snake, width, height) or
            Collision.check_collision_with_food(snake, food)
        )