"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions,
    snake-wall collisions, and snake-self collisions.
    """
    
    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize the collision detector with a segment size.
        
        Args:
            segment_size: The size of each game segment in pixels
        """
        self.segment_size = segment_size
    
    def check_wall_collision(self, head_position: Tuple[int, int], 
                           screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake's head has collided with any wall.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False
    
    def check_self_collision(self, head_position: Tuple[int, int], 
                           snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with any part of its body.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            snake_segments: List of all current snake segment positions
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Skip checking the head against itself
        body_segments = snake_segments[1:]
        
        # Check if head position matches any body segment
        return head_position in body_segments
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return head_position == food_position