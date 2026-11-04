"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """Represents the snake in the game with its position and movement logic."""

    def __init__(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the snake with a starting position.

        Args:
            initial_position: The initial x, y coordinates of the snake's head
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (10, 0)  # Start moving right
        self._grow_pending: int = 0  # Number of segments to grow
        self._size: int = 10  # Size of each segment

    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the current body positions of the snake.

        Returns:
            List of (x, y) tuples representing each segment's position
        """
        return self._body.copy()

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.

        Returns:
            Tuple of (x, y) coordinates representing the head position
        """
        return self._body[0]

    def move(self) -> None:
        """
        Move the snake one step in its current direction.

        Updates the snake's body by removing the tail and adding a new head
        based on the current direction.
        """
        if not self._body:
            return

        # Calculate new head position
        current_head = self._body[0]
        new_head = (
            current_head[0] + self._direction[0],
            current_head[1] + self._direction[1]
        )

        # Add new head
        self._body.insert(0, new_head)

        # Remove tail if no growth is pending
        if self._grow_pending > 0:
            self._grow_pending -= 1
        else:
            self._body.pop()

    def grow(self) -> None:
        """
        Grow the snake by one segment.

        The snake will grow by one segment in the next move.
        """
        self._grow_pending += 1

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.

        Args:
            new_direction: Tuple of (dx, dy) representing the new direction
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction

    def get_segment_rect(self, position: Tuple[int, int]) -> pygame.Rect:
        """
        Get the pygame rectangle representing a snake segment.

        Args:
            position: The (x, y) coordinates of the segment

        Returns:
            pygame.Rect object representing the segment
        """
        return pygame.Rect(position[0], position[1], self._size, self._size)

    def get_body_rects(self) -> List[pygame.Rect]:
        """
        Get all pygame rectangles for the snake body segments.

        Returns:
            List of pygame.Rect objects for each segment
        """
        return [self.get_segment_rect(segment) for segment in self._body]