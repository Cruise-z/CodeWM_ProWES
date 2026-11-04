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

        Updates the snake's body by adding a new head position and removing the tail,
        unless growth is pending.
        """
        if not self._body:
            return

        # Calculate new head position
        head_x, head_y = self._body[0]
        new_head = (head_x + self._direction[0], head_y + self._direction[1])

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

        The snake will grow by one segment in the next move call.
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

    def check_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if the given position collides with any part of the snake's body.

        Args:
            position: Tuple of (x, y) coordinates to check

        Returns:
            True if the position collides with the snake, False otherwise
        """
        return position in self._body

    def check_self_collision(self) -> bool:
        """
        Check if the snake's head collides with any part of its body.

        Returns:
            True if the snake collides with itself, False otherwise
        """
        if len(self._body) < 2:
            return False
        return self.check_collision(self.head)