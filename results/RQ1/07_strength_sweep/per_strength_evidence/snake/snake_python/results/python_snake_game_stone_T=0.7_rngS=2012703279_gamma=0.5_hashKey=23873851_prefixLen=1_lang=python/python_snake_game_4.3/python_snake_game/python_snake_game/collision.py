"""
Collision detection implementation for the Snake game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    such as snake-body collision, snake-boundary collision, and snake-food collision.
    """
    
    @staticmethod
    def check_boundary_collision(snake: Snake, boundary_width: int, boundary_height: int) -> bool:
        """
        Check if the snake has collided with the game boundary.
        
        Args:
            snake: The Snake object to check.
            boundary_width: Width of the game boundary.
            boundary_height: Height of the game boundary.
            
        Returns:
            bool: True if collision with boundary occurred, False otherwise.
        """
        head_x, head_y = snake.head
        return (head_x < 0 or head_x >= boundary_width or 
                head_y < 0 or head_y >= boundary_height)
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check.
            
        Returns:
            bool: True if collision with self occurred, False otherwise.
        """
        # Get all body segments except the head
        body_segments = snake.get_body_segments()
        
        # Check if head collides with any body segment
        return snake.head in body_segments
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake object to check.
            food: The Food object to check against.
            
        Returns:
            bool: True if collision with food occurred, False otherwise.
        """
        return snake.head == food.position