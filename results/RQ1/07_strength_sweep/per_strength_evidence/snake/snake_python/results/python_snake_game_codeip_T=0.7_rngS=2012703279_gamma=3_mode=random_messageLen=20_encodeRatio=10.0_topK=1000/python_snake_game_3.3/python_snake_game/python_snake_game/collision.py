"""
Collision detection module for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection logic for the Snake game."""
    
    @staticmethod
    def check_collision_with_self(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check for collisions.
            
        Returns:
            True if collision detected, False otherwise.
        """
        return snake.check_collision_with_self()
        
    @staticmethod
    def check_collision_with_boundaries(
        snake: Snake, 
        grid_width: int, 
        grid_height: int
    ) -> bool:
        """
        Check if the snake has collided with game boundaries.
        
        Args:
            snake: The Snake instance to check for collisions.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            True if collision detected, False otherwise.
        """
        return snake.check_collision_with_boundaries(grid_width, grid_height)
        
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake instance to check for collisions.
            food: The Food instance to check for collisions.
            
        Returns:
            True if the snake head is at the same position as food, False otherwise.
        """
        snake_head = snake.get_head()
        food_position = food.get_position()
        return snake_head == food_position