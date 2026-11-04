"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing, rendering,
and coordination between game entities.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game entities."""

    def __init__(self, screen_size: Tuple[int, int] = (800, 600)) -> None:
        """
        Initialize the game with screen dimensions.

        Args:
            screen_size: The dimensions of the game screen (width, height)
        """
        self._screen_size = screen_size
        self._screen = None
        self._clock = None
        self._snake = Snake()
        self._food = Food()
        self._collision = Collision(screen_size)
        self._game_over = False
        self._score = 0

    def _initialize_pygame(self) -> None:
        """Initialize pygame and create the game window."""
        pygame.init()
        self._screen = pygame.display.set_mode(self._screen_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()

    def _handle_events(self) -> None:
        """Process pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))

    def _update_game_state(self) -> None:
        """Update the game state including snake movement and collision checks."""
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        head = self._snake.head
        body = self._snake.body
        food_pos = self._food.position
        
        collision_result = self._collision.check_collision(
            head, food_pos, body, boundary_check=True
        )
        
        # Handle collision results
        if collision_result == "food":
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
        elif collision_result == "boundary" or collision_result == "self":
            self._game_over = True

    def _render(self) -> None:
        """Render all game elements to the screen."""
        if self._screen is None:
            return
            
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        segment_size = self._snake.get_segment_size()
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], segment_size, segment_size)
            )
        
        # Draw the food
        food_pos = self._food.position
        food_size = self._food.get_segment_size()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], food_size, food_size)
        )
        
        # Update the display
        pygame.display.flip()

    def run_game(self) -> str:
        """
        Run the main game loop.

        Returns:
            A string indicating the game status ("running", "game_over")
        """
        self._initialize_pygame()
        
        # Main game loop
        while not self._game_over:
            self._handle_events()
            self._update_game_state()
            self._render()
            self._clock.tick(10)  # Control game speed (10 FPS)
        
        # Clean up
        pygame.quit()
        return "game_over"

    def get_score(self) -> int:
        """
        Get the current score.

        Returns:
            The current score
        """
        return self._score

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._snake.reset()
        self._food.reset()
        self._game_over = False
        self._score = 0