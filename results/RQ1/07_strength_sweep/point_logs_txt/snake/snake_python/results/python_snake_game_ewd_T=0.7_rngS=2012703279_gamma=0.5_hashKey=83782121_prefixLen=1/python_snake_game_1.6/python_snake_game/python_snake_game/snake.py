"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import Tuple, List
import pygame


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 initial_direction: Tuple[int, int] = (1, 0),
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with its initial properties.
        
        Args:
            initial_position: The starting position of the snake's head
            initial_direction: The initial direction of movement (dx, dy)
            segment_size: The size of each snake segment
        """
        self.segment_size = segment_size
        self.direction = initial_direction
        self.segments = [initial_position]
        self.grow_pending = 0
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the snake's direction.
        The head moves according to the direction, and subsequent segments
        follow the previous segment's former position.
        """
        if not self.segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.segments[0]
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head position
        self.segments.insert(0, new_head)
        
        # Remove tail if not growing
        if self.grow_pending > 0:
            self.grow_pending -= 1
        else:
            self.segments.pop()
            
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake will grow by one segment the next time it moves.
        """
        self.grow_pending += 1
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Prevents 180-degree turns (e.g., from right to left).
        
        Args:
            new_direction: The new direction vector (dx, dy)
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the head segment
        """
        if not self.segments:
            return (0, 0)
        return self.segments[0]
        
    def get_body_segments(self) -> List[Tuple[int, int]]:
        """
        Get all body segments except the head.
        
        Returns:
            A list of (x, y) coordinates for each body segment
        """
        return self.segments[1:]
        
    def get_all_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments including head and body.
        
        Returns:
            A list of (x, y) coordinates for all segments
        """
        return self.segments.copy()
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the head has collided with any body segment, False otherwise
        """
        if len(self.segments) < 2:
            return False
            
        head = self.get_head_position()
        body = self.get_body_segments()
        
        return head in body