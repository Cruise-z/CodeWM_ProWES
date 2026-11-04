"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    including snake-food, snake-boundary, and snake-self collisions.
    """
    
    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
    def check_food_collision(self, snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            
        Returns:
            True if collision occurred, False otherwise
        """
        return snake_head == food_position
        
    def check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            
        Returns:
            True if collision occurred with boundary, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        return (head_x < 0 or head_x >= self.screen_width or 
                head_y < 0 or head_y >= self.screen_height)
                
    def check_self_collision(self, snake_head: Tuple[int, int], snake_segments: list) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            snake_segments: List of all snake segment positions
            
        Returns:
            True if collision occurred with self, False otherwise
        """
        # Skip the head when checking for self collision
        for segment in snake_segments[1:]:
            if snake_head == segment:
                return True
        return False