"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: List[Tuple[int, int]] = None) -> None:
        """
        Initialize the snake with an optional initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing snake segments.
                              Defaults to a horizontal line at the center.
        """
        if initial_position is None:
            # Default initial position: 3 segments horizontally centered
            self._segments = [
                (10, 10),
                (9, 10),
                (8, 10)
            ]
        else:
            self._segments = initial_position[:]
            
        # Direction: (dx, dy) where dx and dy are -1, 0, or 1
        self._direction = (1, 0)  # Start moving right
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) coordinate tuples representing snake segments.
        """
        return self._segments[:]
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Tuple (x, y) representing the head position.
        """
        return self._segments[0]
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the direction.
        """
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Update segments: shift all positions and add new head
        self._segments = [new_head] + self._segments[:-1]
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the same position as the current tail,
        effectively increasing the snake length.
        """
        # Add a new segment at the position of the last segment (tail)
        tail = self._segments[-1]
        self._segments.append(tail)
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake movement.
        
        Args:
            new_direction: Tuple (dx, dy) where dx and dy are -1, 0, or 1.
                          Must be perpendicular to current direction.
        """
        # Prevent 180-degree turns (can't reverse direction directly)
        current_dx, current_dy = self._direction
        new_dx, new_dy = new_direction
        
        if (current_dx, current_dy) != (-new_dx, -new_dy):
            self._direction = new_direction
            
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get all body segments except the head.
        
        Returns:
            List of (x, y) coordinate tuples representing body segments.
        """
        return self._segments[1:]
        
    def is_colliding_with_self(self) -> bool:
        """
        Check if the snake's head is colliding with its own body.
        
        Returns:
            True if head collides with body, False otherwise.
        """
        head = self.head
        body = self.get_body()
        return head in body