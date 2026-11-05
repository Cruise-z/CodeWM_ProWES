"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position management.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or boundaries.
    """

    def __init__(self, initial_position: Tuple[int, int] = (100, 100)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: str = "RIGHT"
        self._growth_pending: int = 0

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) coordinates representing each segment
        """
        return self._segments.copy()

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Position of the snake's head as (x, y)
        """
        return self._segments[0]

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the positions of all segments based on the current direction.
        """
        if not self._segments:
            return
            
        # Get the current head position
        head_x, head_y = self._segments[0]
        
        # Calculate new head position based on direction
        if self._direction == "UP":
            new_head = (head_x, head_y - 10)
        elif self._direction == "DOWN":
            new_head = (head_x, head_y + 10)
        elif self._direction == "LEFT":
            new_head = (head_x - 10, head_y)
        elif self._direction == "RIGHT":
            new_head = (head_x + 10, head_y)
        else:
            # Default case - no movement
            new_head = (head_x, head_y)
        
        # Add new head position
        new_segments = [new_head] + self._segments[:-1] if len(self._segments) > 1 else [new_head]
        
        # If growth is pending, don't remove the tail
        if self._growth_pending > 0:
            new_segments.append(self._segments[-1])
            self._growth_pending -= 1
        
        self._segments = new_segments

    def change_direction(self, direction: str) -> None:
        """
        Change the direction of the snake.
        
        Prevents 180-degree turns (e.g., from UP to DOWN).
        
        Args:
            direction: The new direction ("UP", "DOWN", "LEFT", "RIGHT")
        """
        # Prevent 180-degree turns
        if (
            (direction == "UP" and self._direction != "DOWN") or
            (direction == "DOWN" and self._direction != "UP") or
            (direction == "LEFT" and self._direction != "RIGHT") or
            (direction == "RIGHT" and self._direction != "LEFT")
        ):
            self._direction = direction

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment.
        
        The new segment will be added at the tail position.
        """
        self._growth_pending += 1

    def get_collision_positions(self) -> List[Tuple[int, int]]:
        """
        Get all positions where collisions might occur.
        
        This includes all segments except the head (since head can't collide with itself).
        
        Returns:
            List of positions where collisions could happen
        """
        return self._segments[1:]