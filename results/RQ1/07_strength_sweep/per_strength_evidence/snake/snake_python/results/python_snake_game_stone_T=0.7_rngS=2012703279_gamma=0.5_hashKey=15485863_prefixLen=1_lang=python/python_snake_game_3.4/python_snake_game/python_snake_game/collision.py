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
    
    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each grid segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions in the game.
        
        Args:
            snake: The Snake instance to check collisions for
            food: The Food instance to check collisions with
            
        Returns:
            A string indicating the type of collision:
            - "none" if no collision occurred
            - "food" if snake head collided with food
            - "wall" if snake head collided with wall
            - "self" if snake head collided with its own body
        """
        # Check if snake head hits the food
        if self._check_food_collision(snake, food):
            return "food"
        
        # Check if snake head hits the wall
        if self._check_wall_collision(snake):
            return "wall"
        
        # Check if snake head hits itself
        if self._check_self_collision(snake):
            return "self"
        
        # No collision occurred
        return "none"
    
    def _check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance
            food: The Food instance
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        snake_head_rect = snake.get_rect(snake.head)
        food_rect = food.get_rect()
        return snake_head_rect.colliderect(food_rect)
    
    def _check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            snake: The Snake instance
            
        Returns:
            True if snake head collides with wall, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside of screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or 
            head_y < 0 or head_y >= self.screen_height):
            return True
        
        return False
    
    def _check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            snake: The Snake instance
            
        Returns:
            True if snake head collides with body, False otherwise
        """
        # Get the head rectangle
        head_rect = snake.get_rect(snake.head)
        
        # Skip the head segment (index 0) when checking for collisions
        # since the head will always collide with itself
        for segment in snake.body[1:]:
            segment_rect = snake.get_rect(segment)
            if head_rect.colliderect(segment_rect):
                return True
        
        return False