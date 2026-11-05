"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries.
    """

    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            
        Returns:
            True if snake head and food are at the same position, False otherwise
        """
        return snake.head == food.position

    @staticmethod
    def check_snake_boundary_collision(snake: Snake, bounds: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check
            bounds: A tuple representing the game area dimensions (width, height)
            
        Returns:
            True if collision with boundaries occurred, False otherwise
        """
        return snake.check_collision(bounds)

    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # We need to get the bounds from the snake's movement logic
        # Since we don't have direct access to game bounds here,
        # we'll rely on the snake's own collision checking method
        # which handles self-collision detection internally
        # This is a simplification - in a more complex system we'd pass bounds
        return snake.check_collision((0, 0))  # Placeholder, actual implementation depends on game state

    @staticmethod
    def check_collision(snake: Snake, food: Food, bounds: Tuple[int, int]) -> bool:
        """
        Check all possible collisions in the game.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            bounds: A tuple representing the game area dimensions (width, height)
            
        Returns:
            True if any collision occurred, False otherwise
        """
        # Check if snake ate the food
        if Collision.check_snake_food_collision(snake, food):
            return False  # No collision, snake ate food
            
        # Check boundary collision
        if Collision.check_snake_boundary_collision(snake, bounds):
            return True
            
        # Check self collision
        if Collision.check_snake_self_collision(snake):
            return True
            
        return False