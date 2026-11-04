"""
Collision detection module for the Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    including snake-head with food, snake-head with itself, and
    snake-head with game boundaries.
    """
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check
            food: The Food object to check
            
        Returns:
            True if the snake's head collides with the food, False otherwise
        """
        snake_head_rect = snake.get_rect(snake.head)
        food_rect = food.get_rect()
        
        return snake_head_rect.colliderect(food_rect)
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if the snake's head collides with any body segment, False otherwise
        """
        # Get the head rectangle
        head_rect = snake.get_rect(snake.head)
        
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake.body[1:]:
            segment_rect = snake.get_rect(segment)
            if head_rect.colliderect(segment_rect):
                return True
        
        return False
    
    @staticmethod
    def check_boundary_collision(snake: Snake, screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            
        Returns:
            True if the snake's head collides with any boundary, False otherwise
        """
        head_x, head_y = snake.head
        segment_size = snake.segment_size
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
        
        return False