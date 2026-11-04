"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    Provides methods to check collisions between the snake's head and food,
    as well as collisions with game boundaries and the snake's own body.
    """
    
    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each grid segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_food_collision(self, snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            food_position: The current position of the food (x, y)
            
        Returns:
            True if the snake head and food positions match, False otherwise
        """
        return snake_head == food_position
    
    def check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the game boundaries.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            
        Returns:
            True if the head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or 
            head_y < 0 or head_y >= self.screen_height):
            return True
        return False
    
    def check_self_collision(self, snake_head: Tuple[int, int], snake_segments: list) -> bool:
        """
        Check if the snake's head collides with any of its body segments.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            snake_segments: List of all snake segment positions
            
        Returns:
            True if the head collides with any body segment, False otherwise
        """
        # Skip the head when checking for collisions with body segments
        for segment in snake_segments[1:]:
            if segment == snake_head:
                return True
        return False