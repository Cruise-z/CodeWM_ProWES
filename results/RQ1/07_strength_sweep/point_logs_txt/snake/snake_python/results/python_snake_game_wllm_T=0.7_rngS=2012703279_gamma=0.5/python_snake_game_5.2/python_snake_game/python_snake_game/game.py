"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, input processing, rendering,
and coordination between game entities.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""

    def __init__(
        self,
        screen_size: Tuple[int, int] = (800, 600),
        initial_snake_position: Tuple[int, int] = (100, 100)
    ) -> None:
        """
        Initialize the game with screen size and initial snake position.

        Args:
            screen_size: Dimensions of the game window (width, height)
            initial_snake_position: Starting position of the snake (x, y)
        """
        self._screen_size = screen_size
        self._screen = None
        self._clock = None
        self._snake = Snake(initial_snake_position)
        self._food = Food()
        self._collision_detector = Collision(screen_size)
        self._game_over = False
        self._score = 0
        self._font = None

    def _initialize_pygame(self) -> None:
        """Initialize pygame and create the game window."""
        pygame.init()
        self._screen = pygame.display.set_mode(self._screen_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        self._font = pygame.font.Font(None, 36)

    def _handle_events(self) -> None:
        """Process pygame events including user input."""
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
        if self._collision_detector.check_collision(self._snake, self._food):
            # Handle collision (game over or food consumption)
            if self._collision_detector.check_wall_collision(self._snake.head):
                self._game_over = True
            elif self._collision_detector.check_snake_collision(self._snake, ignore_tail=True):
                self._game_over = True
            elif self._collision_detector.check_food_collision(self._snake, self._food):
                # Snake ate food - grow and generate new food
                self._snake.grow()
                self._food.reset()
                self._score += 1

    def _render(self) -> None:
        """Render all game elements to the screen."""
        if self._screen is None:
            return
            
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 
                           self._snake.get_segment_size(), 
                           self._snake.get_segment_size())
            )
        
        # Draw the food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], 
                       self._food.get_segment_size(), 
                       self._food.get_segment_size())
        )
        
        # Display score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Display game over message if needed
        if self._game_over:
            game_over_text = self._font.render("Game Over! Press R to restart or Q to quit", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_size[0]//2, self._screen_size[1]//2))
            self._screen.blit(game_over_text, text_rect)
            
        # Update the display
        pygame.display.flip()

    def _handle_game_over_input(self) -> None:
        """Process input during game over state."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_r:
                    # Restart the game
                    self._restart_game()
                elif event.key == pygame.K_q:
                    # Quit the game
                    self._game_over = True

    def _restart_game(self) -> None:
        """Reset the game state to start a new game."""
        self._snake.reset()
        self._food.reset()
        self._game_over = False
        self._score = 0

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Handles initialization, event processing, state updates, and rendering.
        """
        self._initialize_pygame()
        
        # Main game loop
        running = True
        while running:
            if self._game_over:
                self._handle_game_over_input()
            else:
                self._handle_events()
                self._update_game_state()
                
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
            # Check if user wants to quit
            if self._game_over and not self._game_over:
                running = False
                
        # Clean up pygame
        pygame.quit()