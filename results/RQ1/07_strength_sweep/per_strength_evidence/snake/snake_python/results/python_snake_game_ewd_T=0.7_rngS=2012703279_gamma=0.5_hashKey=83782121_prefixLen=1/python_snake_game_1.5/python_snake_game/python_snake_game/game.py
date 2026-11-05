"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and game state management."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the Game with its parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
            initial_speed: Initial speed of the game loop (frames per second)
        """
        # Game window setup
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        self._initial_speed = initial_speed
        
        # Game objects
        self._snake = Snake(segment_size=segment_size)
        self._food = Food(segment_size=segment_size, 
                         screen_width=screen_width, 
                         screen_height=screen_height)
        self._collision = Collision(segment_size=segment_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        self._speed = initial_speed
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score value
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
    
    def _handle_input(self) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Updates the snake's direction based on arrow key presses,
        preventing 180-degree turns.
        """
        keys = pygame.key.get_pressed()
        
        # Get current direction
        current_direction = self._snake.direction
        
        # Determine new direction based on pressed keys
        new_direction = current_direction
        if keys[pygame.K_UP] and current_direction != (0, 1):
            new_direction = (0, -1)
        elif keys[pygame.K_DOWN] and current_direction != (0, -1):
            new_direction = (0, 1)
        elif keys[pygame.K_LEFT] and current_direction != (1, 0):
            new_direction = (-1, 0)
        elif keys[pygame.K_RIGHT] and current_direction != (-1, 0):
            new_direction = (1, 0)
            
        # Update snake direction if changed
        if new_direction != current_direction:
            self._snake.change_direction(new_direction)
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Handles snake movement, collision detection, and food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collision with food
        if self._collision.check_collision(self._snake, self._food):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
            
            # Increase speed slightly with each food eaten
            self._speed = min(self._speed + 0.5, 20)
        
        # Check for self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
    
    def _draw_game_elements(self, screen: pygame.Surface) -> None:
        """
        Draw all game elements on the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(screen, (0, 255, 0), 
                           pygame.Rect(segment[0], segment[1], 
                                     self._segment_size, self._segment_size))
        
        # Draw food
        pygame.draw.rect(screen, (255, 0, 0), 
                        pygame.Rect(self._food.position[0], self._food.position[1],
                                  self._segment_size, self._segment_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, 
                                                       self._screen_height//2))
            screen.blit(game_over_text, text_rect)
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes Pygame, handles events, updates game state,
        and renders the game until the user quits or game ends.
        """
        # Initialize Pygame
        pygame.init()
        
        # Create game window
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create clock for controlling game speed
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        running = False
                    elif event.key == pygame.K_r and self._game_over:
                        # Reset game when 'R' is pressed after game over
                        self._reset_game()
            
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_elements(screen)
            
            # Control game speed
            clock.tick(self._speed)
            
            # Update display
            pygame.display.flip()
        
        # Clean up
        pygame.quit()
    
    def _reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.generate_food()
        self._score = 0
        self._game_over = False
        self._speed = self._initial_speed