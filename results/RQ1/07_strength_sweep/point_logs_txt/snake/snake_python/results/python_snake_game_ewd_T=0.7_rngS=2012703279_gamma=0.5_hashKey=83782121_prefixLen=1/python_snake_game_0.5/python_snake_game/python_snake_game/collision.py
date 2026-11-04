"""
Collision detection implementation for the Python Snake Game.

This module provides the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions
    and snake-boundary collisions.
    """

    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision with
            
        Returns:
            True if snake head and food positions match, False otherwise
        """
        if food.is_eaten:
            return False
            
        return snake.head == food.position

    @staticmethod
    def check_snake_boundary_collision(snake: Snake, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with game boundaries.
        
        Args:
            snake: The Snake instance to check collision for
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
            snake: The Snake instance to check collision for
            
        Returns:
            True if snake collided with itself, False otherwise
        """
        # This method duplicates the logic from Snake.check_collision
        # but is kept here for consistency with the design pattern
        # where Collision class handles all collision-related logic
        if not snake.segments:
            return False
            
        # Check self collision (skip head comparison)
        for segment in snake.segments[1:]:
            if segment == snake.head:
                return True
                
        return False

    @staticmethod
    def check_all_collisions(snake: Snake, food: Food, boundaries: Tuple[int, int]) -> dict:
        """
        Check all possible collision scenarios.
        
        Args:
            snake: The Snake instance to check collisions for
            food: The Food instance to check collisions with
            boundaries: Game area dimensions as (width, height)
            
        Returns:
            Dictionary containing collision status for different scenarios
        """
        return {
            "snake_food": Collision.check_snake_food_collision(snake, food),
            "snake_boundary": Collision.check_snake_boundary_collision(snake, boundaries),
            "snake_self": Collision.check_snake_self_collision(snake)
        }