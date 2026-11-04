"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Python Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """

    @staticmethod
    def check_collision(snake: Snake, food: Food, bounds: Tuple[int, int]) -> dict:
        """
        Check for all types of collisions in the game.
        
        Args:
            snake: The Snake object to check collisions for
            food: The Food object to check against
            bounds: A tuple (width, height) representing the game boundaries
            
        Returns:
            A dictionary containing collision status for different scenarios
        """
        # Check if snake collided with itself or boundaries
        snake_collision = snake.check_collision(bounds)
        
        # Check if snake ate the food
        food_eaten = food.check_eaten(snake.head)
        
        return {
            "snake_collision": snake_collision,
            "food_eaten": food_eaten
        }
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake object to check against
            food: The Food object to check against
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return food.check_eaten(snake.head)
    
    @staticmethod
    def check_boundaries(snake: Snake, bounds: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check boundaries for
            bounds: A tuple (width, height) representing the game boundaries
            
        Returns:
            True if collision with boundaries occurred, False otherwise
        """
        return snake.check_collision(bounds)
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check self-collision for
            
        Returns:
            True if self-collision occurred, False otherwise
        """
        # We only need to check boundaries since snake.check_collision
        # already handles self-collision
        return snake.check_collision((0, 0))