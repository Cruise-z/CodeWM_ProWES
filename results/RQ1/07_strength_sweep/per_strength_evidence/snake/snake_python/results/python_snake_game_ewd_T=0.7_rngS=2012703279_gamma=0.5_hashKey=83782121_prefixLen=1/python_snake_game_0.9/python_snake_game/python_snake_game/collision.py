"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    Provides methods to check collisions between the snake's head and
    various game elements like food, walls, and itself.
    """
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake has collided with anything.
        
        A collision occurs when the snake's head hits the boundary,
        itself, or the food (which triggers growth rather than game over).
        
        Args:
            snake: The Snake instance to check collisions for
            food: The Food instance to check against
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            
        Returns:
            True if a collision occurred that ends the game, False otherwise
        """
        # Check wall collision
        head_rect = snake.get_head_rect()
        if (head_rect.left < 0 or head_rect.right > screen_width or
                head_rect.top < 0 or head_rect.bottom > screen_height):
            return True
            
        # Check self collision (skip the head segment)
        head_position = snake.head
        for segment in snake.segments[1:]:
            if segment == head_position:
                return True
                
        # Check food collision
        if snake.head == food.position:
            return False  # Food collision doesn't end the game, it triggers growth
            
        return False  # No collision detected
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        This method specifically checks for food consumption.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check against
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        return snake.head == food.position