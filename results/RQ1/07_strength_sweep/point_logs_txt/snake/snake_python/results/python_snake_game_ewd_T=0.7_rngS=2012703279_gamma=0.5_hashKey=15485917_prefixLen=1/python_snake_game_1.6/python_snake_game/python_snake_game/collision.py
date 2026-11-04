"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    such as snake self-collision, food collection, and boundary collisions.
    """

    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size

    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of current snake segment positions
            
        Returns:
            True if collision detected, False otherwise
        """
        # Get the head position
        head = snake_segments[0]
        
        # Check if head collides with any other segment
        for segment in snake_segments[1:]:
            if head == segment:
                return True
                
        return False

    def check_boundary_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with game boundaries.
        
        Args:
            head_position: Current position of the snake head
            
        Returns:
            True if collision with boundary detected, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside screen boundaries
        if (head_x < 0 or head_x >= self._screen_width or 
            head_y < 0 or head_y >= self._screen_height):
            return True
            
        return False

    def check_food_collision(self, snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with food.
        
        Args:
            snake_head: Position of the snake head
            food_position: Position of the food
            
        Returns:
            True if collision with food detected, False otherwise
        """
        # Simple distance-based collision detection
        # Using a tolerance to account for pixel-perfect alignment
        tolerance = self._segment_size // 2
        
        head_x, head_y = snake_head
        food_x, food_y = food_position
        
        # Check if head is close enough to food
        if (abs(head_x - food_x) <= tolerance and 
            abs(head_y - food_y) <= tolerance):
            return True
            
        return False