"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the snake game.
    
    Provides methods to check collisions between the snake and various game elements.
    """

    def __init__(self, screen_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the collision detector.
        
        Args:
            screen_size: The dimensions of the game screen (width, height)
            segment_size: The width and height of each snake segment
        """
        self.screen_size = screen_size
        self.segment_size = segment_size
        
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundary.
        
        Args:
            head_position: The x, y coordinates of the snake's head
            
        Returns:
            True if the head is outside the game boundaries, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self.screen_size[0] or 
            head_y < 0 or head_y >= self.screen_size[1]):
            return True
            
        return False
        
    def check_snake_collision(self, head_position: Tuple[int, int], 
                             segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with any of its own segments.
        
        Args:
            head_position: The x, y coordinates of the snake's head
            segments: List of all snake segment positions
            
        Returns:
            True if the head collides with any segment, False otherwise
        """
        # Skip checking the head against itself
        segments_without_head = segments[1:]
        return head_position in segments_without_head
        
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            head_position: The x, y coordinates of the snake's head
            food_position: The x, y coordinates of the food
            
        Returns:
            True if the head collides with the food, False otherwise
        """
        return head_position == food_position
        
    def check_collision(self, head_position: Tuple[int, int], 
                       segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Comprehensive collision check.
        
        Checks for wall collision, self collision, and food collision.
        
        Args:
            head_position: The x, y coordinates of the snake's head
            segments: List of all snake segment positions
            food_position: The x, y coordinates of the food
            
        Returns:
            True if any collision occurred, False otherwise
        """
        # Check wall collision first (highest priority)
        if self.check_wall_collision(head_position):
            return True
            
        # Check self collision
        if self.check_snake_collision(head_position, segments):
            return True
            
        # Check food collision (this would be handled separately in game logic)
        # but included here for completeness
        if self.check_food_collision(head_position, food_position):
            return True
            
        return False