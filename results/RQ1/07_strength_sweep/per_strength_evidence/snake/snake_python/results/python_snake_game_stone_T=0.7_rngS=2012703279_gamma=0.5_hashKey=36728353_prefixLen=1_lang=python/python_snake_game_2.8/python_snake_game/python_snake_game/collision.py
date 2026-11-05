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
    Handles collision detection in the snake game.
    
    This class provides methods to check for various types of collisions
    such as snake-food collision and snake-boundary/self-collision.
    """

    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake object to check collision for
            food: The food object to check collision against
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        return snake.head == food.position

    @staticmethod
    def check_snake_boundary_collision(snake: Snake, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check collision for
            boundaries: The (width, height) of the game area
            
        Returns:
            True if collision with boundary occurred, False otherwise
        """
        return snake.check_collision(boundaries)

    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check collision for
            
        Returns:
            True if self-collision occurred, False otherwise
        """
        # We need to get the boundaries from the snake's internal state
        # Since this is a pure rule module, we'll assume the boundaries 
        # are handled elsewhere and focus on self-collision
        return snake.check_collision((0, 0))  # Placeholder, actual boundaries handled externally

    @staticmethod
    def check_collision(snake: Snake, food: Food, boundaries: Tuple[int, int]) -> bool:
        """
        Check all possible collision types.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check collision against
            boundaries: The (width, height) of the game area
            
        Returns:
            True if any collision occurred, False otherwise
        """
        # Check snake-food collision
        if Collision.check_snake_food_collision(snake, food):
            return True
            
        # Check snake-boundary collision
        if Collision.check_snake_boundary_collision(snake, boundaries):
            return True
            
        # Check snake-self collision
        if Collision.check_snake_self_collision(snake):
            return True
            
        return False