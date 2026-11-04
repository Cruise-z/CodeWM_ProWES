"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    such as snake-food, snake-wall, and snake-self collisions.
    """
    
    def __init__(self, screen_width: int, screen_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with game dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
    def check_collision(self, snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake_segments: List of all snake segment positions
            food_position: Current position of the food
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        # Check if snake head touches food
        head_position = snake_segments[0]
        return head_position == food_position
        
    def check_wall_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake has hit a wall.
        
        Args:
            snake_head: Position of the snake's head
            
        Returns:
            True if snake head hits any wall, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        return (head_x < 0 or head_x >= self.screen_width or 
                head_y < 0 or head_y >= self.screen_height)
        
    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of all snake segment positions
            
        Returns:
            True if snake head collides with any part of its body, False otherwise
        """
        # Get the head position
        head = snake_segments[0]
        
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            if head == segment:
                return True
                
        return False