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
        self._growth_pending = 0

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            Tuple containing the x and y coordinates of the head
        """
        return self._segments[0]

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            List of tuples representing each segment's position
        """
        return self._segments.copy()

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the previous segment's
        position, with the head moving according to the current direction.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Update segments (move each segment to the position of the previous one)
        new_segments = [new_head] + self._segments[:-1]
        self._segments = new_segments
        
        # Handle pending growth
        if self._growth_pending > 0:
            self._growth_pending -= 1
            self._segments.append(self._segments[-1])

    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will grow by one segment in the next move operation.
        This method does not immediately add a segment but marks it for growth.
        """
        self._growth_pending += 1

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: Tuple representing the new direction (dx, dy)
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction

    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head collides with any of its segments, False otherwise
        """
        if len(self._segments) < 2:
            return False
            
        head = self.head
        # Check if head collides with any body segment (excluding the head itself)
        for segment in self._segments[1:]:
            if segment == head:
                return True
        return False

    def get_rect(self) -> pygame.Rect:
        """
        Get a pygame.Rect object representing the snake's bounding box.
        
        Returns:
            pygame.Rect object covering the entire snake
        """
        if not self._segments:
            return pygame.Rect(0, 0, 0, 0)
            
        min_x = min(segment[0] for segment in self._segments)
        max_x = max(segment[0] for segment in self._segments)
        min_y = min(segment[1] for segment in self._segments)
        max_y = max(segment[1] for segment in self._segments)
        
        return pygame.Rect(min_x, min_y, max_x - min_x + self.segment_size, 
                          max_y - min_y + self.segment_size)