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
    Handles collision detection in the game.
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries.
    """
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, width: int, height: int) -> bool:
        """
        Check if the snake has collided with walls, itself, or food.
        
        Args:
            snake: The Snake instance to check collisions for
            food: The Food instance to check for food collision
            width: Width of the game area
            height: Height of the game area
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Check snake-wall collision
        if snake.check_collision(width, height):
            return True
            
        # Check snake-food collision
        if snake.head == food.position:
            return True
            
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check against
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        return snake.head == food.position