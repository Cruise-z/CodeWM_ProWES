"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    Provides methods to check collisions between the snake and various game elements.
    """

    @staticmethod
    def check_wall_collision(snake: Snake, grid_size: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check
            grid_size: Dimensions of the game grid as (width, height)
            
        Returns:
            True if collision with wall occurs, False otherwise
        """
        head_x, head_y = snake.head
        grid_width, grid_height = grid_size
        
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)

    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if collision with self occurs, False otherwise
        """
        return snake.check_collision(snake.head, exclude_tail=True)

    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake object to check
            food: The food object to check
            
        Returns:
            True if collision with food occurs, False otherwise
        """
        return snake.head == food.position