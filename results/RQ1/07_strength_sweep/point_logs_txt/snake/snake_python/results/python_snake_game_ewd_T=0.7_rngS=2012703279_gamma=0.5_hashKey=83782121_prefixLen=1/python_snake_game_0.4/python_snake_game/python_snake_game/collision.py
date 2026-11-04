"""
Collision detection implementation for the Python Snake Game.

This module provides functionality to detect collisions between game entities
such as the snake and food, as well as boundaries and itself.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection logic for the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """

    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            
        Returns:
            True if snake head and food occupy the same position, False otherwise
        """
        if not snake.is_alive or food.is_eaten:
            return False
            
        return snake.head == food.position

    @staticmethod
    def check_snake_boundary_collision(snake: Snake, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with game boundaries.
        
        Args:
            snake: The Snake instance to check
            boundaries: Game area dimensions as (width, height)
            
        Returns:
            True if collision with boundaries occurred, False otherwise
        """
        return snake.check_collision(boundaries)

    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check
            
        Returns:
            True if snake collided with itself, False otherwise
        """
        # This method relies on the snake's internal collision checking
        # We just need to ensure the snake is alive and check its state
        return not snake.is_alive

    @staticmethod
    def check_all_collisions(snake: Snake, food: Food, boundaries: Tuple[int, int]) -> List[str]:
        """
        Check all possible collision scenarios.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            boundaries: Game area dimensions as (width, height)
            
        Returns:
            List of collision types that occurred
        """
        collisions = []
        
        # Check food collision
        if Collision.check_snake_food_collision(snake, food):
            collisions.append("food")
            
        # Check boundary collision
        if Collision.check_snake_boundary_collision(snake, boundaries):
            collisions.append("boundary")
            
        # Check self collision
        if Collision.check_snake_self_collision(snake):
            collisions.append("self")
            
        return collisions