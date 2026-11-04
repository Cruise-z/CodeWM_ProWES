"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and orchestrates
the interaction between the snake, food, and collision detection.
"""

from typing import Tuple
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the game lifecycle and manages game state."""

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (100, 100),
                 window_size: Tuple[int, int] = (800, 600)) -> None:
        """
        Initialize the game with specified parameters.

        Args:
            grid_size: Tuple of (width, height) representing the grid dimensions
            initial_snake_position: Initial position of the snake's head
            window_size: Tuple of (width, height) representing the window dimensions
        """
        self._grid_size = grid_size
        self._window_size = window_size
        
        # Initialize game objects
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(window_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Game constants
        self._cell_size = (window_size[0] // grid_size[0], 
                          window_size[1] // grid_size[1])

    def run_game(self) -> str:
        """
        Run the main game loop.

        Returns:
            String indicating the game result ("game_over" or "quit")
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        pygame.quit()
        return "game_over" if self._game_over else "quit"

    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.

        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))

    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_head = self._snake.head
        snake_body = self._snake.body
        
        # Check boundaries
        if not self._collision.check_boundaries(snake_head):
            self._game_over = True
            return
            
        # Check self collision
        if self._collision.check_self_collision(snake_head, snake_body):
            self._game_over = True
            return
            
        # Check food collision
        if self._collision.check_food_collision(snake_head, self._food.position):
            # Grow the snake and generate new food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(snake_body)

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.body:
            rect = pygame.Rect(
                segment[0] * self._cell_size[0],
                segment[1] * self._cell_size[1],
                self._cell_size[0],
                self._cell_size[1]
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw the food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size[0],
            self._food.position[1] * self._cell_size[1],
            self._cell_size[0],
            self._cell_size[1]
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Update the display
        pygame.display.flip()