"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, 
                       screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake has collided with food, itself, or the walls.
        
        Args:
            snake: The Snake instance to check collisions for
            food: The Food instance to check collisions with
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            
        Returns:
            True if a collision occurred, False otherwise
        """
        # Check collision with food
        if Collision.check_food_collision(snake, food):
            return True
            
        # Check collision with self
        if snake.check_collision_with_self():
            return True
            
        # Check collision with walls
        if snake.check_collision_with_walls(screen_width, screen_height):
            return True
            
        return False
        
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance
            food: The Food instance
            
        Returns:
            True if the snake head is at the same position as the food,
            False otherwise
        """
        snake_head = snake.get_head_position()
        food_position = food.get_position()
        
        return snake_head == food_position