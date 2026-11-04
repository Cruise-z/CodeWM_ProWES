"""
Collision detection module for the Python Snake Game.

This module implements the Collision class which handles collision
detection between the snake and food, as well as snake self-collision.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check if the snake has collided
    with food or with itself.
    """
    
    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize the Collision handler.
        
        Args:
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake_head: The current position of the snake head (x, y)
            food_position: The current position of the food (x, y)
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == food_position
    
    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of all snake segment positions (x, y)
            
        Returns:
            True if the snake head collides with any part of its body, False otherwise
        """
        # Get the head position
        head = snake_segments[0]
        
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            if head == segment:
                return True
                
        return False