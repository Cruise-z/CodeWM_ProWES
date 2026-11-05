"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, including wall collisions,
    self-collision, and food consumption.
    """
    
    def __init__(self, screen_width: int, screen_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with any wall.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or 
            head_y < 0 or head_y >= self.screen_height):
            return True
            
        return False
    
    def check_self_collision(self, head_position: Tuple[int, int], 
                           body_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            body_segments: List of (x, y) coordinates for body segments
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Check if head position matches any body segment position
        for segment in body_segments:
            if segment == head_position:
                return True
                
        return False
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with food.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        # Simple bounding box collision check
        head_rect = pygame.Rect(head_position[0], head_position[1], 
                               self.segment_size, self.segment_size)
        food_rect = pygame.Rect(food_position[0], food_position[1], 
                               self.segment_size, self.segment_size)
        
        return head_rect.colliderect(food_rect)