"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic including wall collisions and self-collisions.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay such as wall collisions and
    self-collisions (hitting itself).
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize collision detector with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with any wall.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            
        Returns:
            True if the head is outside the game boundaries, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self.grid_width * self.segment_size or
            head_y < 0 or head_y >= self.grid_height * self.segment_size):
            return True
        
        return False
    
    def check_self_collision(self, head_position: Tuple[int, int], 
                           segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            segments: List of all snake segment positions
            
        Returns:
            True if the head collides with any body segment, False otherwise
        """
        # Skip the head when checking for collisions with body
        body_segments = segments[1:]
        
        # Check if head position matches any body segment
        for segment in body_segments:
            if segment == head_position:
                return True
        
        return False
    
    def check_collision(self, head_position: Tuple[int, int], 
                       segments: List[Tuple[int, int]]) -> bool:
        """
        Check if any collision has occurred.
        
        Combines wall collision and self collision checks.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            segments: List of all snake segment positions
            
        Returns:
            True if any collision has occurred, False otherwise
        """
        return (self.check_wall_collision(head_position) or 
                self.check_self_collision(head_position, segments))