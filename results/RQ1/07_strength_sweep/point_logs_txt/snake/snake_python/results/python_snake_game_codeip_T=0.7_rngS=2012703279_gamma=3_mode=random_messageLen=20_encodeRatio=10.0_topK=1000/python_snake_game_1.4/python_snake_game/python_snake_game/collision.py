"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check.
            food: The Food instance to check against.
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise.
        """
        return snake.head == food.position
    
    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check.
            
        Returns:
            True if the snake has collided with itself, False otherwise.
        """
        return snake.check_collision_with_self()
    
    @staticmethod
    def check_snake_boundary_collision(snake: Snake, width: int, height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check.
            width: Width of the game area.
            height: Height of the game area.
            
        Returns:
            True if the snake has collided with boundaries, False otherwise.
        """
        return snake.check_collision_with_boundaries(width, height)
    
    @staticmethod
    def check_all_collisions(
        snake: Snake, 
        food: Food, 
        width: int, 
        height: int
    ) -> Tuple[bool, bool, bool]:
        """
        Check all possible collision conditions.
        
        Args:
            snake: The Snake instance to check.
            food: The Food instance to check against.
            width: Width of the game area.
            height: Height of the game area.
            
        Returns:
            A tuple of (food_collision, self_collision, boundary_collision) boolean values.
        """
        food_collision = Collision.check_snake_food_collision(snake, food)
        self_collision = Collision.check_snake_self_collision(snake)
        boundary_collision = Collision.check_snake_boundary_collision(snake, width, height)
        
        return (food_collision, self_collision, boundary_collision)