"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the game.
    
    The snake is represented as a list of coordinates, where each coordinate
    represents a segment of the snake's body. The first element is the head
    of the snake.
    """
    
    def __init__(self, initial_position: List[Tuple[int, int]] = None):
        """
        Initialize the snake with an optional initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing snake segments.
                              Defaults to a horizontal line at the center.
        """
        if initial_position is None:
            # Default initial position: 3 segments in the middle of the screen
            self._segments = [
                (10, 10),
                (9, 10),
                (8, 10)
            ]
        else:
            self._segments = initial_position[:]
            
        self._direction = (1, 0)  # Start moving right
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) coordinates representing snake segments
        """
        return self._segments[:]
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            (x, y) coordinate of the snake's head
        """
        return self._segments[0]
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's segments by removing the tail and adding a new
        head at the new position.
        """
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Update segments: remove tail and add new head
        self._segments = [new_head] + self._segments[:-1]
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the same position as the current tail,
        effectively increasing the snake length.
        """
        # Get the current tail position
        tail = self._segments[-1]
        
        # Add new segment at the tail position
        self._segments.append(tail)
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: New direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns (can't move opposite to current direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_collision_positions(self) -> List[Tuple[int, int]]:
        """
        Get all positions where collisions might occur.
        
        This includes all segments of the snake except the head, since
        the head can collide with itself when moving in a straight line.
        
        Returns:
            List of (x, y) coordinates that represent potential collision points
        """
        # Return all segments except the head (which is the first element)
        return self._segments[1:]
        
    def reset(self, initial_position: List[Tuple[int, int]] = None) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: New initial position for the snake.
                              If None, uses default starting position.
        """
        if initial_position is None:
            # Reset to default initial position
            self._segments = [
                (10, 10),
                (9, 10),
                (8, 10)
            ]
        else:
            self._segments = initial_position[:]
            
        self._direction = (1, 0)  # Reset direction to right