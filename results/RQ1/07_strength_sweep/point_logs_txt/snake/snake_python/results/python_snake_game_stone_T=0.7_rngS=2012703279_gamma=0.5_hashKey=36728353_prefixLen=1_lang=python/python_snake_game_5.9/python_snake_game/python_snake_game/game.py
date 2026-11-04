"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle, handling the game loop,
input processing, rendering, and state management.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the snake game lifecycle."""

    def __init__(self, screen_size: Tuple[int, int] = (800, 600),
                 cell_size: int = 10, 
                 initial_speed: int = 10) -> None:
        """
        Initialize the game with screen dimensions and settings.

        Args:
            screen_size: Tuple of (width, height) representing the screen dimensions
            cell_size: Size of each grid cell in pixels
            initial_speed: Initial game speed (frames per second)
        """
        self._screen_width, self._screen_height = screen_size
        self._cell_size = cell_size
        self._initial_speed = initial_speed
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food((self._screen_width // cell_size, 
                          self._screen_height // cell_size), cell_size)
        self._collision = Collision(screen_size, cell_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        self._running = False
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Define colors
        self._black = (0, 0, 0)
        self._white = (255, 255, 255)
        self._green = (0, 255, 0)
        self._red = (255, 0, 0)

    def _handle_input(self) -> None:
        """
        Process user input for changing snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
            elif event.type == pygame.KEYDOWN:
                if self._game_over and event.key == pygame.K_SPACE:
                    # Restart game if space is pressed after game over
                    self._restart_game()
                elif not self._game_over:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -self._cell_size))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, self._cell_size))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-self._cell_size, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((self._cell_size, 0))

    def _update(self) -> None:
        """
        Update game state including snake movement and collision detection.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        head_pos = self._snake.head
        body_pos = self._snake.body
        
        # Check wall collision
        if self._collision.check_wall_collision(head_pos):
            self._game_over = True
            return
            
        # Check self collision
        if self._collision.check_self_collision(head_pos, body_pos):
            self._game_over = True
            return
            
        # Check food collision
        if self._collision.check_food_collision(head_pos, self._food.position):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        self._screen.fill(self._black)
        
        # Draw snake
        for segment_rect in self._snake.get_body_rects():
            pygame.draw.rect(self._screen, self._green, segment_rect)
            
        # Draw food
        pygame.draw.rect(self._screen, self._red, self._food.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, self._white)
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, self._white)
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, self._white)
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self._screen_width//2, self._screen_height//2 + 30))
            
            self._screen.blit(game_over_text, game_over_rect)
            self._screen.blit(restart_text, restart_rect)
            
        # Update display
        pygame.display.flip()

    def _restart_game(self) -> None:
        """
        Reset game state to initial values.
        """
        self._snake = Snake()
        self._food.generate_food()
        self._score = 0
        self._game_over = False

    def run_game(self) -> str:
        """
        Run the main game loop.

        Returns:
            String indicating the outcome of the game run
        """
        self._running = True
        
        while self._running:
            self._handle_input()
            self._update()
            self._render()
            
            # Control game speed
            self._clock.tick(self._initial_speed)
            
        return "Game ended successfully"