"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as collisions with food,
    boundaries, and the snake's own body.
    """
    
    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        
    def check_collision_with_food(self, snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if the snake head and food positions match, False otherwise
        """
        return snake_head == food_position
        
    def check_collision_with_boundaries(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            snake_head: The current position of the snake's head
            
        Returns:
            True if the snake head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self._screen_width or 
            head_y < 0 or head_y >= self._screen_height):
            return True
            
        return False
        
    def check_collision_with_self(self, snake_head: Tuple[int, int], snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_head: The current position of the snake's head
            snake_segments: List of all snake segment positions
            
        Returns:
            True if the snake head collides with any body segment, False otherwise
        """
        # Skip the first segment (head) when checking for collisions
        for segment in snake_segments[1:]:
            if snake_head == segment:
                return True
        return False