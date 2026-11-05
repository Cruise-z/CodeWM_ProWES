"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-self collisions,
    boundary collisions, and food consumption collisions.
    """
    
    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check for self-collision.
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        return snake.check_collision_with_self()
    
    @staticmethod
    def check_boundary_collision(snake: Snake, width: int, height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check for boundary collision.
            width: The width of the game area.
            height: The height of the game area.
            
        Returns:
            True if the snake's head is outside the game boundaries,
            False otherwise.
        """
        return snake.check_collision_with_bounds(width, height)
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake instance to check for food collision.
            food: The Food instance to check against.
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise.
        """
        return food.is_eaten(snake.body)
    
    @staticmethod
    def check_game_over(snake: Snake, width: int, height: int) -> bool:
        """
        Check if the game is over due to collision.
        
        A game is considered over if the snake collides with itself
        or with the boundaries of the game area.
        
        Args:
            snake: The Snake instance to check for game over conditions.
            width: The width of the game area.
            height: The height of the game area.
            
        Returns:
            True if the game is over, False otherwise.
        """
        return (
            Collision.check_snake_self_collision(snake) or
            Collision.check_boundary_collision(snake, width, height)
        )