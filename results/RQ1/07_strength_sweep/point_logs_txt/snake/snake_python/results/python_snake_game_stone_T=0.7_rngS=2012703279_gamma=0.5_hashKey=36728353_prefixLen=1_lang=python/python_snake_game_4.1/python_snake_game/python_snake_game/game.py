"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle, handling the game loop,
input processing, rendering, and state management.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the snake game lifecycle."""

    def __init__(self, screen_size: Tuple[int, int] = (800, 600),
                 grid_size: Tuple[int, int] = (80, 60),
                 cell_size: int = 10,
                 initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.

        Args:
            screen_size: Tuple of (width, height) representing the screen dimensions
            grid_size: Tuple of (width, height) representing the grid dimensions
            cell_size: Size of each grid cell in pixels
            initial_speed: Initial game speed (frames per second)
        """
        # Game constants
        self._screen_width, self._screen_height = screen_size
        self._grid_width, self._grid_height = grid_size
        self._cell_size = cell_size
        self._initial_speed = initial_speed
        
        # Game state
        self._running = False
        self._score = 0
        self._game_over = False
        
        # Initialize game objects
        self._snake = Snake((self._grid_width // 2 * cell_size,
                           self._grid_height // 2 * cell_size))
        self._food = Food(grid_size, cell_size)
        self._collision = Collision(screen_size, cell_size)
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Game speed
        self._speed = initial_speed

    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
            elif event.type == pygame.KEYDOWN:
                if self._game_over and event.key == pygame.K_SPACE:
                    # Restart game
                    self._restart_game()
                elif not self._game_over:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -self._cell_size))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, self._cell_size))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-self._cell_size, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((self._cell_size, 0))

    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checks.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        head_pos = self._snake.head
        body_pos = self._snake.body
        food_pos = self._food.position
        
        # Check for food collision
        if self._collision.check_food_collision(head_pos, food_pos):
            # Grow snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
            
            # Increase speed slightly every 5 foods
            if self._score % 5 == 0:
                self._speed = min(self._speed + 1, 30)
        
        # Check for other collisions (wall or self)
        if (self._collision.check_wall_collision(head_pos) or
            self._collision.check_self_collision(head_pos, body_pos)):
            self._game_over = True

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment_rect in self._snake.get_body_rects():
            pygame.draw.rect(self._screen, (0, 255, 0), segment_rect)
        
        # Draw food
        pygame.draw.rect(self._screen, (255, 0, 0), self._food.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self._screen_width//2, self._screen_height//2 + 30))
            
            self._screen.blit(game_over_text, game_over_rect)
            self._screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()

    def _restart_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake = Snake((self._grid_width // 2 * self._cell_size,
                           self._grid_height // 2 * self._cell_size))
        self._food.generate_food()
        self._score = 0
        self._game_over = False
        self._speed = self._initial_speed

    def run_game(self) -> str:
        """
        Run the main game loop.

        Returns:
            String indicating the game result ("game_over" or "quit")
        """
        self._running = True
        
        while self._running:
            self._handle_events()
            self._update_game_state()
            self._render()
            self._clock.tick(self._speed)
        
        return "quit" if not self._running else "game_over"

    def get_score(self) -> int:
        """
        Get the current game score.

        Returns:
            Current score as an integer
        """
        return self._score

    def is_game_over(self) -> bool:
        """
        Check if the game is currently over.

        Returns:
            True if game is over, False otherwise
        """
        return self._game_over

    def get_snake(self) -> Snake:
        """
        Get the snake instance.

        Returns:
            Snake instance
        """
        return self._snake

    def get_food(self) -> Food:
        """
        Get the food instance.

        Returns:
            Food instance
        """
        return self._food

    def get_collision(self) -> Collision:
        """
        Get the collision detector instance.

        Returns:
            Collision instance
        """
        return self._collision