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
    Main game class that orchestrates the Snake game lifecycle.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            segment_size: Size of each snake segment in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self._food = Food(segment_size=segment_size)
        self._collision = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize Pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
        # Font for score display
        self._font = pygame.font.Font(None, 36)

    def _handle_events(self) -> None:
        """
        Handle Pygame events including user input.
        
        Processes keyboard input to change snake direction and handle quit events.
        """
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
        """
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for boundary collisions
        if self._collision.check_boundary_collision(
            self._snake, 
            (self._screen_width, self._screen_height)
        ):
            self._game_over = True
            return
            
        # Check for self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            return
            
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow snake and increase score
            self._snake.grow()
            self._score += 10
            
            # Reset food to generate new position
            self._food.reset()
            
        # Generate food if not already generated
        if not self._food._generated:  # Direct access to private attribute for testing
            self._food.generate_food(
                (self._screen_width, self._screen_height),
                self._snake.segments
            )

    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        Renders the snake, food, and score display.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(
                self._food.position[0], 
                self._food.position[1], 
                self._segment_size, 
                self._segment_size
            )
        )
        
        # Draw score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if applicable
        if self._game_over:
            game_over_text = self._font.render("Game Over! Press SPACE to restart", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(game_over_text, text_rect)
        
        # Update display
        pygame.display.flip()

    def _restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self._snake = Snake(
            initial_position=(self._screen_width // 2, self._screen_height // 2),
            segment_size=self._segment_size
        )
        self._food = Food(segment_size=self._segment_size)
        self._game_over = False
        self._score = 0

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling events, updating
        game state, and rendering the display until the game is exited.
        """
        running = True
        
        while running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
            # Check if user wants to quit
            if self._game_over and not pygame.event.get(pygame.QUIT):
                # Wait for user to press space to restart
                pass
            elif self._game_over:
                running = False