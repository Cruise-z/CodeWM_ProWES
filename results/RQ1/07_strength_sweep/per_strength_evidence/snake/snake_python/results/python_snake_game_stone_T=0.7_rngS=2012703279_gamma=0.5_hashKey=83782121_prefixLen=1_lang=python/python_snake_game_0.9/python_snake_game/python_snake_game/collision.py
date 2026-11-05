"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    Provides methods to check collisions between the snake's head and food,
    as well as collisions with game boundaries and the snake's own body.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and grid cell
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size

    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision with
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        snake_head_rect = snake.get_rect()
        food_rect = food.get_rect()
        
        return snake_head_rect.colliderect(food_rect)

    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake's head collides with the game boundaries.
        
        Args:
            snake: The Snake instance to check boundary collision for
            
        Returns:
            True if snake head collides with screen boundaries, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or
            head_y < 0 or head_y >= self.screen_height):
            return True
            
        return False

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake: The Snake instance to check self collision for
            
        Returns:
            True if snake head collides with any body segment, False otherwise
        """
        return snake.collides_with_self()