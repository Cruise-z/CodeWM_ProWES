"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake and food, as well as snake self-collision.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with segment size.
        
        Args:
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
    
    def check_collision(self, snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_segments: List of (x, y) coordinates for each snake segment
            food_position: Position of the food as (x, y) tuple
            
        Returns:
            True if the snake's head collides with the food, False otherwise
        """
        if not snake_segments:
            return False
            
        head = snake_segments[0]
        return head == food_position
    
    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake_segments: List of (x, y) coordinates for each snake segment
            
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise
        """
        if not snake_segments or len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            if head == segment:
                return True
        return False