"""
Snake entity implementation for the Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to user input.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position and segment size.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
        self.grow_pending: bool = False
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the previous segment's
        position, with the head moving according to the current direction.
        """
        if not self.segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.segments[0]
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Shift all segments to the next position
        new_segments = [new_head]
        for i in range(len(self.segments) - 1):
            new_segments.append(self.segments[i])
            
        self.segments = new_segments
        
        # If we're growing, add a new segment at the tail
        if self.grow_pending:
            tail_x, tail_y = self.segments[-1]
            self.segments.append((tail_x, tail_y))
            self.grow_pending = False
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction, with validation to prevent 180-degree turns.
        
        Args:
            new_direction: The new direction as (dx, dy) where dx and dy are -1, 0, or 1
        """
        # Prevent 180-degree turns (can't go opposite to current direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
    
    def grow(self) -> None:
        """
        Mark the snake to grow by one segment on the next move.
        
        The actual growth happens during the next call to move().
        """
        self.grow_pending = True
    
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        if not self.segments:
            return (0, 0)
        return self.segments[0]
    
    def get_all_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake segments.
        
        Returns:
            A list of (x, y) coordinates for each segment
        """
        return self.segments.copy()
    
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any part of its body,
            False otherwise
        """
        if len(self.segments) < 2:
            return False
            
        head = self.get_head_position()
        # Check if head collides with any body segment except the tail
        for segment in self.segments[1:]:
            if segment == head:
                return True
        return False