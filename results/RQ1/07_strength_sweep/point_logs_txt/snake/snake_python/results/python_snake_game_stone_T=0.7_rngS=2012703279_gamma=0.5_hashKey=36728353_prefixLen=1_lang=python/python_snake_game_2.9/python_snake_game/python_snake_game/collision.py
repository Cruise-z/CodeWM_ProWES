"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries.
    """

    def __init__(self, screen_size: Tuple[int, int], 
                 segment_size: int = 20) -> None:
        """
        Initialize collision detector with screen dimensions.
        
        Args:
            screen_size: Tuple representing the screen dimensions (width, height)
            segment_size: The width and height of each grid cell
        """
        self.screen_size = screen_size
        self.segment_size = segment_size

    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake instance to check
            
        Returns:
            True if the snake's head collides with the screen boundaries,
            False otherwise
        """
        head_x, head_y = snake.head
        
        screen_width, screen_height = self.screen_size
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake instance to check
            
        Returns:
            True if the snake collides with itself, False otherwise
        """
        return snake.check_self_collision()

    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake instance to check
            food: The food instance to check
            
        Returns:
            True if the snake's head overlaps with the food, False otherwise
        """
        snake_rect = snake.get_rect()
        food_rect = food.get_rect()
        return snake_rect.colliderect(food_rect)