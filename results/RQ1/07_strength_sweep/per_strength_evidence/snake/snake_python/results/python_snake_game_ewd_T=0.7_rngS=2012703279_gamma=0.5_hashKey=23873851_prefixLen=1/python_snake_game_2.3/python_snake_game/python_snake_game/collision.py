"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check if collisions occur between
    the snake and food, or between the snake and the game boundaries.
    """

    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has collided with the food or boundaries.
        
        Args:
            snake: The snake object to check for collisions.
            food: The food object to check for collision.
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
            
        Returns:
            True if a collision occurred, False otherwise.
        """
        # Check if snake head collides with food
        if snake.head == food.position:
            return True
            
        # Check if snake head collides with boundaries
        head_x, head_y = snake.head
        if head_x < 0 or head_x >= grid_width or head_y < 0 or head_y >= grid_height:
            return True
            
        # Check if snake head collides with its own body
        if snake.head in snake.body[1:]:
            return True
            
        return False

    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The snake object to check for collision.
            food: The food object to check for collision.
            
        Returns:
            True if the snake head collides with the food, False otherwise.
        """
        return snake.head == food.position

    @staticmethod
    def check_boundary_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake's head collides with the game boundaries.
        
        Args:
            snake: The snake object to check for collision.
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
            
        Returns:
            True if the snake head collides with boundaries, False otherwise.
        """
        head_x, head_y = snake.head
        return head_x < 0 or head_x >= grid_width or head_y < 0 or head_y >= grid_height

    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake's head collides with its own body.
        
        Args:
            snake: The snake object to check for collision.
            
        Returns:
            True if the snake head collides with its body, False otherwise.
        """
        return snake.head in snake.body[1:]