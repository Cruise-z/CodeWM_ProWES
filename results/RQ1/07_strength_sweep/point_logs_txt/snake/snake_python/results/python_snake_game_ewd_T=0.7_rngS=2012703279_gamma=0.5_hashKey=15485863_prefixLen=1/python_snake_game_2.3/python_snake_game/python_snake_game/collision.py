"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check collision for
            food: The Food object to check collision with
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        snake_head = snake.head
        food_rect = food.get_rect()
        
        # Create a rectangle for the snake head
        snake_head_rect = snake_head[0], snake_head[1], snake.head[0] + snake.segment_size, snake.head[1] + snake.segment_size
        
        # Check if rectangles overlap
        return (
            snake_head_rect[0] < food_rect.right and
            snake_head_rect[2] > food_rect.left and
            snake_head_rect[1] < food_rect.bottom and
            snake_head_rect[3] > food_rect.top
        )
    
    @staticmethod
    def check_boundary_collision(snake: Snake, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check collision for
            boundaries: A tuple (width, height) representing game area boundaries
            
        Returns:
            True if collision with boundaries occurred, False otherwise
        """
        return snake.check_collision(boundaries)
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check collision for
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        return snake.check_self_collision()