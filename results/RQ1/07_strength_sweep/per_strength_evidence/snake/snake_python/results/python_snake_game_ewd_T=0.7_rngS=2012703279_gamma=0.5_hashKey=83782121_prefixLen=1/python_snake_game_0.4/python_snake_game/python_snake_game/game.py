"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game flow.
    
    This class manages the game state, handles user input, updates game objects,
    and renders the game screen.
    """

    def __init__(self, window_width: int = 800, window_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            window_width: Width of the game window in pixels
            window_height: Height of the game window in pixels
        """
        self._window_width = window_width
        self._window_height = window_height
        self._game_area = (window_width, window_height)
        
        # Initialize game objects
        self._snake = Snake(initial_position=(window_width // 2, window_height // 2))
        self._food = Food()
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((window_width, window_height))
        self._clock = pygame.time.Clock()
        
        # Generate initial food
        self._generate_new_food()

    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score as integer
        """
        return self._score

    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over

    def _generate_new_food(self) -> None:
        """Generate new food at a random position not occupied by the snake."""
        self._food.generate_food(
            self._game_area,
            self._snake.segments
        )

    def _handle_input(self) -> None:
        """Handle user input for snake direction changes."""
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction based on pressed keys
        for key, direction in directions.items():
            if keys[key]:
                self._snake.change_direction(direction)
                break

    def _update_game_state(self) -> None:
        """Update the game state including snake movement and collision checks."""
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check collisions
        collisions = self._collision.check_all_collisions(
            self._snake,
            self._food,
            self._game_area
        )
        
        # Handle collisions
        for collision_type in collisions:
            if collision_type == "boundary" or collision_type == "self":
                self._game_over = True
                return
            elif collision_type == "food":
                # Grow snake and generate new food
                self._snake.grow()
                self._score += 10
                self._generate_new_food()
                break

    def _render(self) -> None:
        """Render the game state to the screen."""
        # Fill background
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
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._window_width//2, self._window_height//2))
            self._screen.blit(game_over_text, text_rect)
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handling input, updating game state,
        rendering the display, and managing the game clock.
        """
        running = True
        
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Restart game on spacebar when game over
                    if self._game_over and event.key == pygame.K_SPACE:
                        # Reset game state
                        self._snake = Snake(initial_position=(self._window_width // 2, self._window_height // 2))
                        self._score = 0
                        self._game_over = False
                        self._generate_new_food()
            
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS

    def get_game_state(self) -> dict:
        """
        Get current game state information.
        
        Returns:
            Dictionary containing current game state data
        """
        return {
            "snake_segments": self._snake.segments,
            "food_position": self._food.position,
            "score": self._score,
            "game_over": self._game_over
        }