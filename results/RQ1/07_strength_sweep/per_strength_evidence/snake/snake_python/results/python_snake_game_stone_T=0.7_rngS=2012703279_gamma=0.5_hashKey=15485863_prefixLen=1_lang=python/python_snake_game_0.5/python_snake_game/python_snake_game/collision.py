"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check various types of collisions
    including snake-head with food, snake-head with boundaries,
    and snake-head with itself.
    """
    
    @staticmethod
    def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
        """
        Check if two pygame rectangles collide with each other.
        
        Args:
            rect1: First rectangle to check
            rect2: Second rectangle to check
            
        Returns:
            True if the rectangles collide, False otherwise
        """
        return rect1.colliderect(rect2)
    
    @staticmethod
    def check_boundary_collision(head_rect: pygame.Rect, 
                                screen_width: int, 
                                screen_height: int) -> bool:
        """
        Check if the snake head has collided with the game boundaries.
        
        Args:
            head_rect: Rectangle representing the snake head position
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            
        Returns:
            True if collision with boundary occurred, False otherwise
        """
        # Create boundary rectangles
        left_boundary = pygame.Rect(0, 0, 1, screen_height)
        right_boundary = pygame.Rect(screen_width - 1, 0, 1, screen_height)
        top_boundary = pygame.Rect(0, 0, screen_width, 1)
        bottom_boundary = pygame.Rect(0, screen_height - 1, screen_width, 1)
        
        # Check collision with any boundary
        return (Collision.check_collision(head_rect, left_boundary) or
                Collision.check_collision(head_rect, right_boundary) or
                Collision.check_collision(head_rect, top_boundary) or
                Collision.check_collision(head_rect, bottom_boundary))
    
    @staticmethod
    def check_self_collision(head_rect: pygame.Rect, 
                           segments: list) -> bool:
        """
        Check if the snake head has collided with any part of its body.
        
        Args:
            head_rect: Rectangle representing the snake head position
            segments: List of (x, y) tuples representing all snake segments
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Create a rectangle for each segment except the head
        for segment in segments[1:]:
            segment_rect = pygame.Rect(segment[0], segment[1], 20, 20)
            if Collision.check_collision(head_rect, segment_rect):
                return True
        return False