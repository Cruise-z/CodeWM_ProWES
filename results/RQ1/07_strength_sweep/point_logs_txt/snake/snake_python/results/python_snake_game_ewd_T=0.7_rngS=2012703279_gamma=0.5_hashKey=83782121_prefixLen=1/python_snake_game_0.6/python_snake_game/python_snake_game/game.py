"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing, rendering,
and coordination between game entities like Snake, Food, and Collision.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, handles user input, updates game objects,
    and renders the game screen.
    """

    def __init__(self, window_width: int = 800, window_height: int = 600) -> None:
        """
        Initialize the Game instance.
        
        Args:
            window_width: Width of the game window in pixels
            window_height: Height of the game window in pixels
        """
        self._window_width = window_width
        self._window_height = window_height
        self._window = None
        self._clock = None
        self._snake = None
        self._food = None
        self._score = 0
        self._game_over = False
        
        # Initialize Pygame components
        pygame.init()
        self._window = pygame.display.set_mode((window_width, window_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Initialize game objects
        self._initialize_game_objects()

    def _initialize_game_objects(self) -> None:
        """Initialize the snake and food objects."""
        # Create snake at center of screen
        initial_snake_pos = (
            self._window_width // 2,
            self._window_height // 2
        )
        self._snake = Snake(initial_snake_pos)
        
        # Create food
        self._food = Food()
        self._food.generate_food(
            (self._window_width, self._window_height),
            self._snake.segments
        )

    def _handle_events(self) -> None:
        """Process user input events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if not self._game_over:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
                else:
                    # Restart game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self._restart_game()

    def _update(self) -> None:
        """Update game state."""
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision = Collision.check_collision(
            self._snake.head,
            self._food.position,
            (self._window_width, self._window_height),
            self._snake.segments
        )
        
        # Handle collision
        if collision:
            # Check if it was food collision
            if Collision.check_food_collision(
                self._snake.head,
                self._food.position
            ):
                # Grow snake and generate new food
                self._snake.grow()
                self._score += 10
                self._food.consume()
                self._food.generate_food(
                    (self._window_width, self._window_height),
                    self._snake.segments
                )
            else:
                # Game over due to boundary or self collision
                self._game_over = True

    def _render(self) -> None:
        """Render the game state to the screen."""
        # Fill background
        self._window.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._window,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 20, 20)
            )
        
        # Draw food
        if not self._food.is_eaten:
            pygame.draw.rect(
                self._window,
                (255, 0, 0),  # Red color
                pygame.Rect(self._food.position[0], self._food.position[1], 20, 20)
            )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._window.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self._window_width//2, self._window_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self._window_width//2, self._window_height//2 + 30))
            
            self._window.blit(game_over_text, game_over_rect)
            self._window.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()

    def _restart_game(self) -> None:
        """Restart the game to initial state."""
        self._score = 0
        self._game_over = False
        self._initialize_game_objects()

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling events,
        updating game state, and rendering the display.
        """
        running = True
        while running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
            # Check if user wants to quit
            if self._game_over and not self._game_over:
                running = False
        
        # Clean up
        pygame.quit()