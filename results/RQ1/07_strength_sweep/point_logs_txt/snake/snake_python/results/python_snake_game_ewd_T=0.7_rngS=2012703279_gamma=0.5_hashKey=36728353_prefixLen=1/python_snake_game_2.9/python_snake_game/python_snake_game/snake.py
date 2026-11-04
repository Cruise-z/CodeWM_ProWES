"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the boundaries.
    """

    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20) -> None:
        """
        Initialize the snake with a starting position and segment size.
        
        Args:
            initial_position: The initial position of the snake's head (x, y)
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction = (1, 0)  # Start moving right
        self._growth_pending = 0  # Number of segments to grow

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of (x, y) coordinates representing each segment
        """
        return self._segments.copy()

    def move(self, bounds: Tuple[int, int]) -> None:
        """
        Move the snake one step in its current direction.
        
        Args:
            bounds: The (width, height) of the game area
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head_x = head_x + dx * self.segment_size
        new_head_y = head_y + dy * self.segment_size
        
        # Handle boundary wrapping (optional feature)
        width, height = bounds
        new_head_x = new_head_x % width
        new_head_y = new_head_y % height
        
        # Add new head
        new_segments = [(new_head_x, new_head_y)]
        
        # Add existing body segments (except tail if no growth pending)
        if self._growth_pending > 0:
            # Keep all current segments since we're growing
            new_segments.extend(self._segments)
            self._growth_pending -= 1
        else:
            # Remove tail segment, keep rest
            new_segments.extend(self._segments[:-1])
            
        self._segments = new_segments

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: A tuple (dx, dy) representing the new direction
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction

    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will grow by one segment in the next move.
        """
        self._growth_pending += 1

    def check_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if the given position collides with any part of the snake.
        
        Args:
            position: The (x, y) position to check
            
        Returns:
            True if the position collides with the snake, False otherwise
        """
        return position in self._segments

    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head collides with any part of its body, False otherwise
        """
        if len(self._segments) < 2:
            return False
            
        head = self.head
        # Check if head collides with any body segment except the last one
        # (which is the segment that was just moved away from)
        return head in self._segments[1:]