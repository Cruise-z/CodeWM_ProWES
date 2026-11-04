"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and coordinates
between the snake, food, and collision detection components.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game loop, handles user input,
    updates game state, and renders the game world.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600)) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_size: The dimensions of the game window as (width, height)
        """
        self._screen_size = screen_size
        self._screen = None
        self._clock = None
        self._snake = None
        self._food = None
        self._boundaries = screen_size
        self._running = False
        
        # Initialize game components
        self._initialize_components()

    def _initialize_components(self) -> None:
        """Initialize all game components."""
        # Create snake at center of screen
        center_x = self._screen_size[0] // 2
        center_y = self._screen_size[1] // 2
        self._snake = Snake((center_x, center_y))
        
        # Create food
        self._food = Food(self._screen_size)
        
        # Create pygame objects
        self._screen = pygame.display.set_mode(self._screen_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()

    def _handle_input(self) -> None:
        """Handle user input for snake direction changes."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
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
        """Update the game state for one frame."""
        # Move the snake
        self._snake.move()
        
        # Check collisions
        collisions = Collision.check_collisions(
            self._snake, 
            self._food, 
            self._boundaries
        )
        
        # Handle collisions
        if 'food' in collisions:
            self._snake.grow()
            self._food.consume()
            
        if 'boundary' in collisions or 'self' in collisions:
            self._running = False
            
        # Generate new food if needed
        if self._food.is_eaten:
            self._food.generate_food()

    def _render(self) -> None:
        """Render the current game state to the screen."""
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 20, 20)
            )
        
        # Draw food
        if not self._food.is_eaten:
            pygame.draw.rect(
                self._screen,
                (255, 0, 0),  # Red color
                pygame.Rect(self._food.position[0], self._food.position[1], 20, 20)
            )
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        self._running = True
        
        while self._running:
            self._handle_input()
            self._update_game_state()
            self._render()
            self._clock.tick(10)  # 10 FPS
            
        pygame.quit()
        return "game_over" if self._running else "quit"