"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    Provides methods to check various types of collisions that can occur
    during gameplay such as snake-food collisions and snake-boundary collisions.
    """
    
    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check collision for
            food: The Food object to check collision with
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        if food.is_eaten():
            return False
            
        return snake.head == food.position
        
    @staticmethod
    def check_snake_boundary_collision(snake: Snake, screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake has collided with the screen boundaries.
        
        Args:
            snake: The Snake object to check collision for
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            
        Returns:
            True if the snake's head is outside the screen boundaries, False otherwise
        """
        return snake.check_collision_with_boundaries(screen_width, screen_height)
        
    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check collision for
            
        Returns:
            True if the snake's head has collided with any of its body segments, False otherwise
        """
        return snake.check_collision_with_self()
        
    @staticmethod
    def check_all_collisions(snake: Snake, food: Food, screen_width: int, screen_height: int) -> dict:
        """
        Check all possible collision scenarios.
        
        Args:
            snake: The Snake object to check collisions for
            food: The Food object to check collisions with
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            
        Returns:
            A dictionary containing boolean values for each type of collision check
        """
        return {
            'food': Collision.check_snake_food_collision(snake, food),
            'boundary': Collision.check_snake_boundary_collision(snake, screen_width, screen_height),
            'self': Collision.check_snake_self_collision(snake)
        }