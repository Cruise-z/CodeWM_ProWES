"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking within the game world.
"""

from typing import Tuple, List
import pygame


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and has collision detection capabilities.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position and segment size.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
        self.grow_pending: int = 0  # Number of segments to grow
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        if not self.segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.segments[0]
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head position
        self.segments.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self.grow_pending > 0:
            self.grow_pending -= 1
        else:
            self.segments.pop()
            
    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will grow by one segment in the next move operation.
        """
        self.grow_pending += 1
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction.
        
        Prevents the snake from reversing into itself by checking that
        the new direction is not opposite to the current direction.
        
        Args:
            new_direction: New direction as (dx, dy) tuple
        """
        # Prevent reversing into itself
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            Position of the snake's head as (x, y) tuple
        """
        if not self.segments:
            return (0, 0)
        return self.segments[0]
        
    def get_body_segments(self) -> List[Tuple[int, int]]:
        """
        Get all body segments except the head.
        
        Returns:
            List of positions for all body segments
        """
        return self.segments[1:]
        
    def get_all_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake including head and body.
        
        Returns:
            List of positions for all snake segments
        """
        return self.segments[:]
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any body segment,
            False otherwise
        """
        if len(self.segments) < 2:
            return False
            
        head = self.segments[0]
        # Check if head collides with any body segment
        for segment in self.segments[1:]:
            if head == segment:
                return True
        return False