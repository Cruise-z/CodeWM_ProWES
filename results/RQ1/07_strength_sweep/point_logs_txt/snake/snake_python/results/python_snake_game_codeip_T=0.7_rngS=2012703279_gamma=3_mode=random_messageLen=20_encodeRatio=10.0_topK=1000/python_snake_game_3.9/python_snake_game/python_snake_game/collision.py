"""
Collision detection module for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision_with_food(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check.
            food: The Food instance to check against.
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise.
        """
        return snake.get_head_position() == food.get_position()
    
    @staticmethod
    def check_collision_with_self(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check.
            
        Returns:
            True if the snake has collided with itself, False otherwise.
        """
        return snake.check_collision_with_self()
    
    @staticmethod
    def check_collision_with_boundary(snake: Snake, width: int, height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check.
            width: Width of the game area.
            height: Height of the game area.
            
        Returns:
            True if the snake has collided with the boundary, False otherwise.
        """
        return snake.check_collision_with_boundary(width, height)
    
    @staticmethod
    def check_all_collisions(snake: Snake, food: Food, width: int, height: int) -> List[str]:
        """
        Check all possible collisions and return a list of collision types.
        
        Args:
            snake: The Snake instance to check.
            food: The Food instance to check against.
            width: Width of the game area.
            height: Height of the game area.
            
        Returns:
            List of collision types as strings. Possible values are:
            - "food": Snake ate the food
            - "self": Snake collided with itself
            - "boundary": Snake collided with game boundary
        """
        collisions = []
        
        if Collision.check_collision_with_food(snake, food):
            collisions.append("food")
            
        if Collision.check_collision_with_self(snake):
            collisions.append("self")
            
        if Collision.check_collision_with_boundary(snake, width, height):
            collisions.append("boundary")
            
        return collisions